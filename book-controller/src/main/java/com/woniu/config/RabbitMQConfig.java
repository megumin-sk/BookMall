package com.woniu.config;

import com.woniu.util.ConstantUtil;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.annotation.Resource;
import java.util.HashMap;

@Configuration
public class RabbitMQConfig {
    @Resource
    private RabbitTemplate rabbitTemplate;
    @Bean
    public Queue checkOrderQueue(){
        return new Queue(ConstantUtil.RABBIT_QUEUE_CHECK_ORDER_STATUS);
    }

    @Bean
    public CustomExchange checkOrderExchange(){
        HashMap<String,Object> map = new HashMap<>();
        map.put("x-delayed-type","topic");
        return new CustomExchange(
                ConstantUtil.RABBIT_CUSTOM_EXCHANGE,
                "x-delayed-message",
                true,
                false,
                map
        );
    }

    @Bean
    public Binding checkOrderQueueToExchange(){
        return BindingBuilder.bind(checkOrderQueue()).to(checkOrderExchange()).with(ConstantUtil.ROUTING_KEY_KILL_ORDER).noargs();
    }
    //异步生成订单  topic
    @Bean
    public Queue killOrderQueue(){
        return new Queue(ConstantUtil.RABBIT_QUEUE_KILL_ORDER);
    }

    @Bean
    public TopicExchange killOrderExchange(){
        return new TopicExchange(ConstantUtil.RABBIT_EXCHANGE_TOPIC);
    }

    @Bean
    public Binding killOrderQueueToExchange(){
        return BindingBuilder.bind(killOrderQueue()).to(killOrderExchange()).with(ConstantUtil.ROUTING_KEY_KILL_ORDER);
    }
}
