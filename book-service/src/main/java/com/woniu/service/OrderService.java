package com.woniu.service;

import com.woniu.dto.OrderDTO;
import com.woniu.util.ResponseUtil;

import java.text.ParseException;

public interface OrderService {
    ResponseUtil addOrder(OrderDTO orderDTO) throws ParseException, InterruptedException;
}
