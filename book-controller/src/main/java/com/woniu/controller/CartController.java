package com.woniu.controller;

import com.woniu.entity.Cart;
import com.woniu.service.AddressService;
import com.woniu.service.CartService;
import com.woniu.util.ResponseUtil;
import com.woniu.util.UserContext;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.text.ParseException;

@RestController
@RequestMapping("/cart")
@CrossOrigin
public class CartController {

    @Resource
    private CartService cartService;

    @Resource
    private AddressService addressService;

    @PostMapping("/addCart")
    public ResponseUtil addCart(@RequestBody Cart cart, HttpServletRequest request) throws ParseException {
        Integer userId = UserContext.getUserId();
        cart.setUserId(userId);
        return cartService.addCart(cart);
    }

    @GetMapping("/queryAddById")
    public ResponseUtil queryAddById() throws ParseException {
        return addressService.queryById(UserContext.getUserId());
    }

    @GetMapping
    public ResponseUtil queryCart() throws ParseException {
        return cartService.queryCartById(UserContext.getUserId());
    }

    @PutMapping("/update")
    public ResponseUtil updateCart(@RequestBody Cart cart){
        return cartService.updateCart(cart);
    }
}
