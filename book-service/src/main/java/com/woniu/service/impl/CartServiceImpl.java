package com.woniu.service.impl;

import com.woniu.entity.Book;
import com.woniu.entity.Cart;
import com.woniu.mapper.BookMapper;
import com.woniu.mapper.CartMapper;
import com.woniu.service.CartService;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service("cartService")
@Transactional
public class CartServiceImpl implements CartService {

    @Resource
    private CartMapper cartMapper;

    @Resource
    private BookMapper bookMapper;

        @Override
    public ResponseUtil addCart(Cart cart) {
        Cart existingCart = cartMapper.queryByUserIdAndBookId(cart);
        Integer result;
        if (existingCart == null){
            result = cartMapper.addCart(cart);
        } else {
            // 累加购买数量
            cart.setBuyNum(existingCart.getBuyNum() + cart.getBuyNum());
            // 设置要更新的购物车记录的ID
            cart.setId(existingCart.getId());
            result = cartMapper.updateCart(cart);
        }
        return result > 0 ? ResponseUtil.get(ResponseEnum.ADD_CART_SUCCESS)
                : ResponseUtil.get(ResponseEnum.ADD_CART_FAIL);
    }

    @Override
    public ResponseUtil queryCartById(Integer id) {
        Cart cart1 = new Cart();
        cart1.setUserId(id);
        List<Cart> carts = cartMapper.queryByUserId(cart1);
        if (!carts.isEmpty()){
            List<Integer> ids = new ArrayList<>();
            for (Cart cart : carts) {
                ids.add(cart.getBookId());
            }
            List<Book> bookList = bookMapper.queryByIds(ids);
            for (Book item : bookList) {
                for (Cart cart : carts) {
                    if(Objects.equals(cart.getBookId(), item.getId())){
                        String [] ignoreProperties = {"id","status"};
                        BeanUtils.copyProperties(item,cart,ignoreProperties);
                    }
                }
            }
        }
        return ResponseUtil.get(ResponseEnum.OK,carts);
    }

    @Override
    public ResponseUtil updateCart(Cart cart) {
            return cartMapper.updateCart(cart) > 0 ? ResponseUtil.get(ResponseEnum.OK)
                    : ResponseUtil.get(ResponseEnum.FAIL);
    }
}
