package com.woniu.service.impl;

import com.woniu.dto.OrderDTO;
import com.woniu.entity.Cart;
import com.woniu.entity.Order;
import com.woniu.entity.OrderItem;
import com.woniu.mapper.BookMapper;
import com.woniu.mapper.CartMapper;
import com.woniu.mapper.OrderMapper;
import com.woniu.publisher.CustomerPublisher;
import com.woniu.service.OrderService;
import com.woniu.service.utils.SnowflakeIdGenerator;
import com.woniu.service.utils.UserContext;
import com.woniu.util.ConstantUtil;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service("orderService")
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Resource
    private CartMapper cartMapper;

    @Resource
    private OrderMapper orderMapper;

    @Resource
    private BookMapper bookMapper;

    @Resource
    private SnowflakeIdGenerator snowflakeIdGenerator;

    @Resource
    private RedisTemplate redisTemplateInit;

    @Resource
    private RabbitTemplate rabbitTemplate;

    @Resource
    private CustomerPublisher customerPublisher;

    @Override
    public ResponseUtil addOrder(OrderDTO orderDTO) throws ParseException, InterruptedException {
        if (CollectionUtils.isEmpty(orderDTO.getIds())) {
            return ResponseUtil.get(ResponseEnum.FAIL, "购物车不能为空");
        }
        List<Cart> cartList = cartMapper.queryByUserIds(orderDTO.getIds());
        List<String> collect = cartList.stream()
                .filter(item -> item.getBuyNum() > item.getStoreCount())
                .map(item -> item.getName())
                .collect(Collectors.toList());
        if(!CollectionUtils.isEmpty(collect)){
            return ResponseUtil.get(ResponseEnum.FAIL,collect);
        }
        Order order = new Order();
        String orderId = String.valueOf(snowflakeIdGenerator.nextId());
        order.setOrderNum(orderId);
        order.setStatus(1);
        order.setUserId(UserContext.getUserId());
        order.setAddressId(orderDTO.getAddressId());
        order.setCreateTime(new java.util.Date());
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (int i = 0;i < cartList.size();i++){
            Cart cart = cartList.get(i);
            BigDecimal sum = cart.getPrice().multiply(new BigDecimal(cart.getBuyNum()));
            totalPrice = totalPrice.add(sum);
        }
        order.setTotalPrice(totalPrice);
        orderMapper.addOrder(order);
        List<OrderItem> itemList = new ArrayList<>();
        for (Cart cart : cartList) {
            OrderItem orderItem = new OrderItem();
            orderItem.setBookId(cart.getBookId());
            orderItem.setBookName(cart.getName());
            orderItem.setPrice(cart.getPrice());
            orderItem.setBuyCount(cart.getBuyNum());
            orderItem.setSumPrice(cart.getPrice().multiply(new BigDecimal(cart.getBuyNum())));
            orderItem.setOrderId(orderId);
            orderItem.setCreateTime(new Date());
            itemList.add(orderItem);
        }
        orderMapper.addOrderBatch(itemList);
        //修改购物车状态
        cartMapper.batchUpdateStatus(orderDTO.getIds());
        //修改库存
        bookMapper.batchUpdateBuyCount(cartList);
        //更新缓存
        updateCountAndRedis(cartList);
        //发送延时消息
        customerPublisher.send(order.getOrderNum(),ConstantUtil.ORDER_TTL);
        return ResponseUtil.get(ResponseEnum.OK, order);
    }

private void updateCountAndRedis(List<Cart> cartList) throws InterruptedException {
        List<String> collect = cartList.stream().map(e -> e.getBookId().toString()).collect(Collectors.toList());
        redisTemplateInit.opsForHash().delete(ConstantUtil.REDIS_BOOK_DETAIL,collect.toArray());
        //修改数据库中的库存和购买量
        bookMapper.batchUpdateBuyCount(cartList);
        Thread.sleep(200);
        redisTemplateInit.opsForHash().delete(ConstantUtil.REDIS_BOOK_DETAIL,collect.toArray());
}
}
