package com.woniu.service;

import com.woniu.entity.Cart;
import com.woniu.util.ResponseUtil;

public interface CartService {
    ResponseUtil addCart(Cart cart);
    ResponseUtil queryCartById(Integer id);
    ResponseUtil updateCart(Cart cart);
}
