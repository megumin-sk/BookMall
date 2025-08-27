package com.woniu.publisher;

import com.woniu.util.ConstantUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
@Slf4j
public class CustomerPublisher implements RabbitTemplate.ConfirmCallback,RabbitTemplate.ReturnsCallback{
    @Resource
    private RabbitTemplate rabbitTemplate;

    //生产者发送消息
    public void send(String msg, Integer ttl) {
        rabbitTemplate.setConfirmCallback(this);
        rabbitTemplate.setReturnCallback(this);
        rabbitTemplate.convertAndSend(
                ConstantUtil.RABBIT_CUSTOM_EXCHANGE,
                ConstantUtil.ROUTING_KEY_CHECK_ORDER_STATUS,
                msg,
                message -> {
                    message.getMessageProperties().setDelay(ttl);
                    return message;
                }
        );
    }

    //确认信息是否发送成功
    @Override
    public void confirm(CorrelationData correlationData, boolean flag, String s) {
        if (!flag){
            System.out.println("消息发送失败");
        }
    }

    //路由错误的处理
    @Override
    public void returnedMessage(ReturnedMessage returnedMessage) {
        System.out.println("消息重发");
    }
}
