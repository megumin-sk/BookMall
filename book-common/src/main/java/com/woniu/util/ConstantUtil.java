package com.woniu.util;

public interface ConstantUtil {
    // 在常量中就定义好带冒号的标准格式
    String REDIS_JWT_KEY = "jwt:userId:"; //
    String REDIS_BOOK_INDEX = "book:all";
    String REDIS_BOOK_DETAIL = "book:detail:";
    String REDIS_BOOK_SINGLE = "book:bookId:";
    String REDIS_KILL_BOOK = "kill:book:";
    String REDIS_LOCK = "lock:";
    String REDIS_KILL_ORDER = "kill:order:";
    // rabbitMQ 相关
    Integer ORDER_TTL = 1000 * 15;
    // 延迟队列
    String RABBIT_QUEUE_CHECK_ORDER_STATUS = "checkOrderStatus";
    String RABBIT_CUSTOM_EXCHANGE = "customExchange";
    String ROUTING_KEY_CHECK_ORDER_STATUS = "checkOrderStatus";

    String RABBIT_QUEUE_KILL_ORDER = "killOrderQueue";
    String RABBIT_EXCHANGE_TOPIC = "killOrderExchange";
    String ROUTING_KEY_KILL_ORDER = "killOrder";
}