package com.woniu.mapper;

import com.woniu.entity.Order;
import com.woniu.entity.OrderItem;

import java.util.List;

public interface OrderMapper {
    Integer addOrder(Order order);
    Integer addOrderBatch(List<OrderItem> orders);
    Integer updateStatusByOrderNum(String orderNum);
    Order queryByOrderNum(String orderNum);
}
