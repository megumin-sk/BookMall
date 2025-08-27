package com.woniu.consumer;

import com.rabbitmq.client.Channel;
import com.woniu.entity.Order;
import com.woniu.mapper.OrderMapper;
import com.woniu.publisher.CustomerPublisher;
import com.woniu.util.ConstantUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.io.IOException;

@Component
@Slf4j
public class CheckOrderConsumer {
    @Resource
    private OrderMapper orderMapper;
    @Resource
    private CustomerPublisher customerPublisher;
    @RabbitListener(queues = {ConstantUtil.RABBIT_QUEUE_CHECK_ORDER_STATUS})
    public void consume(String msg, Channel channel, Message message) {
        try{
            //具体的业务处理，在延迟一段时间后进行订单取消的业务将状态设为4
            log.info("延迟队列收到消息");
            Order order = orderMapper.queryByOrderNum(msg);
            if (order == null) {
                log.warn("订单不存在");
                channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
                return;
            }
            //判断订单状态
            if (order.getStatus() == 1) {
                orderMapper.updateStatusByOrderNum(order.getOrderNum());
            } else {
                log.info("订单状态已经变化");
            }
            // 4. 确认消息
            channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
        } catch (Exception e) {
            e.printStackTrace();
            try {
                // 发生异常，消息不重新入队，防止循环
                channel.basicNack(message.getMessageProperties().getDeliveryTag(),
                        false,false);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }
}
