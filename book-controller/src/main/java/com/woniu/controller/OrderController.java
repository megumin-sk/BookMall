package com.woniu.controller;

import com.woniu.dto.OrderDTO;
import com.woniu.mapper.CartMapper;
import com.woniu.service.OrderService;
import com.woniu.util.ResponseUtil;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.text.ParseException;

@RestController
@RequestMapping("/order")
public class OrderController {

    @Resource
    private OrderService orderService;
    @Resource
    private CartMapper cartMapper;
    @PostMapping
    public ResponseUtil addOrder(@RequestBody OrderDTO orderDTO) throws ParseException, InterruptedException {
        return orderService.addOrder(orderDTO);
    }
}
