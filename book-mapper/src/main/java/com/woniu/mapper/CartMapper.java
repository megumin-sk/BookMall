package com.woniu.mapper;

import com.woniu.entity.Cart;

import java.util.List;

public interface CartMapper {
    Integer addCart(Cart cart);
    Integer updateCart(Cart cart);
    List<Cart> queryByUserId(Cart cart);
    Cart queryByUserIdAndBookId(Cart cart);
    List<Cart> queryByUserIds(List<Integer> ids);
    Integer batchUpdateStatus(List<Integer> ids);
}
