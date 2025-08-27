package com.woniu.consumer;


import com.alibaba.fastjson.JSON;
import com.rabbitmq.client.Channel;
import com.woniu.entity.KillOrder;
import com.woniu.mapper.KillBookMapper;
import com.woniu.util.ConstantUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

@Component
@Slf4j
public class killOrderConsumer {
    @Resource
    private KillBookMapper killBookMapper;
    @Resource
    private RedisTemplate redisTemplateInit;
    @RabbitListener(queues = {ConstantUtil.RABBIT_QUEUE_KILL_ORDER})
    public void consume(String msg, Channel channel, Message message){
        try {
            log.info("消费者收到消息 : {}",msg);
            Thread.sleep(4000);
            KillOrder killOrder = JSON.parseObject(msg,KillOrder.class);
            String killNum = redisTemplateInit.opsForValue().get(ConstantUtil.REDIS_KILL_ORDER+killOrder.getKillOrderNum()).toString();
            if (killNum != null){
                killBookMapper.addKillOrder(killOrder);
                redisTemplateInit.delete(ConstantUtil.REDIS_KILL_ORDER);
                log.info("秒杀成功");
            }
            channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                channel.basicNack(message.getMessageProperties().getDeliveryTag(),false,false);
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
