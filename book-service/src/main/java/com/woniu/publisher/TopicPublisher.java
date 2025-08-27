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
public class TopicPublisher implements RabbitTemplate.ConfirmCallback,RabbitTemplate.ReturnsCallback{
    @Resource
    private RabbitTemplate rabbitTemplate;

    public void send(String msg,String routingKey){
        rabbitTemplate.setConfirmCallback(this);
        rabbitTemplate.setReturnCallback(this);
        rabbitTemplate.convertAndSend(ConstantUtil.RABBIT_EXCHANGE_TOPIC,routingKey,msg);
    }
    @Override
    public void confirm(CorrelationData correlationData, boolean ack, String cause) {
        if (!ack){
            System.out.println("消息发送失败");
        }
    }

    @Override
    public void returnedMessage(ReturnedMessage returnedMessage) {
        System.out.println("消息发送失败");
    }
}
