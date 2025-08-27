package com.woniu.service.impl;

import com.alibaba.fastjson.JSON;
import com.woniu.entity.KillBook;
import com.woniu.entity.KillOrder;
import com.woniu.mapper.KillBookMapper;
import com.woniu.publisher.TopicPublisher;
import com.woniu.service.KillBookService;
import com.woniu.service.utils.SnowflakeIdGenerator;
import com.woniu.service.utils.UserContext;
import com.woniu.util.ConstantUtil;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.text.ParseException;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service("killService")
public class KillBookServiceImpl implements KillBookService {
    @Resource
    private KillBookMapper killBookMapper;
    @Resource
    private RedissonClient redissonClient;
    @Resource
    private RedisTemplate redisTemplateInit;;
    @Resource
    private RabbitTemplate rabbitTemplate;
    @Resource
    private TopicPublisher topicPublisher;
    @Override
    public ResponseUtil addKillBook(KillBook killBook) {
        redisTemplateInit.opsForHash().put(ConstantUtil.REDIS_KILL_BOOK,killBook.getBookId() + "",killBook);
        Integer integer = killBookMapper.addKillBook(killBook);
        return integer > 0 ? ResponseUtil.get(ResponseEnum.KILL_BOOK_ADD_SUCCESS) : ResponseUtil.get(ResponseEnum.KILL_BOOK_ADD_FAIL);
    }

    @Override
    public ResponseUtil queryAll() {
        Map map = redisTemplateInit.opsForHash().entries(ConstantUtil.REDIS_KILL_BOOK);
        return ResponseUtil.get(ResponseEnum.OK, map);
    }

    @Override
    public ResponseUtil queryById(Integer id) {
        KillBook killBook = (KillBook) redisTemplateInit.opsForHash().get(ConstantUtil.REDIS_KILL_BOOK,id + "");
        return killBook != null ? ResponseUtil.get(ResponseEnum.OK,killBook) : ResponseUtil.get(ResponseEnum.FAIL);
    }

    @Override
    public ResponseUtil startKill(Integer id) {
        RLock lock = redissonClient.getLock(ConstantUtil.REDIS_LOCK + id);
        try {
            Boolean flag = lock.tryLock(2,3, TimeUnit.SECONDS);
            if(flag){
                //获得锁
                KillBook killBook = (KillBook) redisTemplateInit.opsForHash().get(ConstantUtil.REDIS_KILL_BOOK,id + "");
                if (killBook != null && killBook.getKillNum() > 0){
                    killBook.setKillNum(killBook.getKillNum() - 1);
                    System.out.println("剩余库存" + killBook.getKillNum());
                    redisTemplateInit.opsForHash().put(ConstantUtil.REDIS_KILL_BOOK,id + "",killBook);
                }else {
                    return ResponseUtil.get(ResponseEnum.KILL_BOOK_FAIL);
                }
                //生成订单
                KillOrder killOrder = new KillOrder();
                //利用雪花算法来生成订单号
                SnowflakeIdGenerator snowflakeIdGenerator = new SnowflakeIdGenerator();
                long snow = snowflakeIdGenerator.nextId();
                killOrder.setKillOrderNum(snow + "");
                System.out.println(killOrder.getKillOrderNum());
                killOrder.setBookId(killBook.getBookId());
                killOrder.setPrice(killBook.getDiscountPrice());
                killOrder.setStatus("1");
                killOrder.setAddressId(1);
                killOrder.setCreateTime(new Date());
                killOrder.setUserId(UserContext.getUserId());
                redisTemplateInit.opsForValue().set(ConstantUtil.REDIS_KILL_ORDER + killOrder.getKillOrderNum(),killOrder.getKillOrderNum());
                //将killOrder转化为 json类型的格式
                String jsonString = JSON.toJSONString(killOrder);
                //将killOrder作为消息体来发送
                topicPublisher.send(jsonString,ConstantUtil.ROUTING_KEY_KILL_ORDER);
                return ResponseUtil.get(ResponseEnum.KILL_BOOK_SUCCESS,killOrder);
            }else {
                return ResponseUtil.get(ResponseEnum.KILL_BOOK_FAIL);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ParseException e) {
            throw new RuntimeException(e);
        } finally {
            if (lock.isLocked() && lock.isHeldByCurrentThread()){
                lock.unlock();
            }
        }
        //获取redisson当前秒杀书的锁
//        RLock lock = redissonClient.getLock(ConstantUtil.REDIS_LOCK + id);
//        try {
//            //设置锁超时时间，2为等待时间，3为持续时间，设置持续时间是为了防止锁的死锁导致资源的浪费
//            boolean flag = lock.tryLock(2, 3, TimeUnit.SECONDS);
//            if(flag){
//                //获得锁后开始执行秒杀
//                KillBook killBook = (KillBook) redisTemplateInit.opsForHash().get(ConstantUtil.REDIS_KILL_BOOK,id + "");
//                if (killBook != null && killBook.getKillNum() > 0){
//                    killBook.setKillNum(killBook.getKillNum() - 1);
//                    System.out.println("剩余库存" + killBook.getKillNum());
//                    redisTemplateInit.opsForHash().put(ConstantUtil.REDIS_KILL_BOOK,id + "",killBook);
//                    return ResponseUtil.get(ResponseEnum.KILL_BOOK_SUCCESS);
//                }else {
//                    return ResponseUtil.get(ResponseEnum.KILL_BOOK_FAIL);
//                }
//            }else {
//                //锁没有获取成功
//                return ResponseUtil.get(ResponseEnum.FAIL);
//            }
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }finally {
//            //释放锁
//            if (lock.isLocked() && lock.isHeldByCurrentThread()){
//                lock.unlock();
//            }
//        }
//    }

//    @Override
//    public ResponseUtil startKill(Integer id) {
//        UUID uuid = UUID.randomUUID();
//        Boolean flag = redisTemplateInit.opsForValue().setIfAbsent(ConstantUtil.REDIS_LOCK,uuid,5, TimeUnit.SECONDS);
//        try {
//            if(flag){
//                //获得锁
//                KillBook killBook = (KillBook) redisTemplateInit.opsForHash().get(ConstantUtil.REDIS_KILL_BOOK,id + "");
//                if (killBook != null && killBook.getKillNum() > 0){
//                    killBook.setKillNum(killBook.getKillNum() - 1);
//                    System.out.println("剩余库存" + killBook.getKillNum());
//                    redisTemplateInit.opsForHash().put(ConstantUtil.REDIS_KILL_BOOK,id + " ",killBook);
//                    return ResponseUtil.get(ResponseEnum.KILL_BOOK_SUCCESS);
//                }else {
//                    return ResponseUtil.get(ResponseEnum.KILL_BOOK_FAIL);
//                }
//            }else {
//                return ResponseUtil.get(ResponseEnum.KILL_BOOK_FAIL);
//            }
//        }finally {
//            redisTemplateInit.delete(ConstantUtil.REDIS_LOCK);
//        }
    }

    @Override
    public ResponseUtil queryByOrderNum(String orderNum) {
        KillOrder killOrder = killBookMapper.queryByKillNum(orderNum);
        return killOrder != null ? ResponseUtil.get(ResponseEnum.OK,killOrder) : ResponseUtil.get(ResponseEnum.FAIL);
    }

}
