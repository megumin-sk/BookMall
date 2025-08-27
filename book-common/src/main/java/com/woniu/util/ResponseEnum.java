package com.woniu.util;

import lombok.Getter;

@Getter
public enum ResponseEnum {
    BOOK_NOT_EXIST(404,"图书不存在"),
    BOOK_QUERY_ERROR(402,"图书查询失败"),
    BOOK_QUERY_OK(200,"图书查询成功"),
    BOOK_ADD_ERROR(403,"图书添加失败"),
    OK(200,"操作成功"),
    FAIL(500,"操作失败"),
    USER_NOT_EXIST(1001,"用户不存在"),
    USER_PASSWORD_ERROR(1002,"用户密码错误"),
    ADD_CART_SUCCESS(200,"添加购物车成功"),
    ADD_CART_FAIL(500,"添加购物车失败"),
    KILL_BOOK_ADD_SUCCESS(200,"秒杀书籍添加成功"),
    KILL_BOOK_ADD_FAIL(500,"秒杀书籍添加失败"),
    KILL_BOOK_SUCCESS(200,"秒杀成功"),
    KILL_BOOK_FAIL(500,"秒杀失败");

    private Integer code;
    private String msg;

     ResponseEnum(Integer code,String msg){
        this.code = code;
        this.msg = msg;
    }
}
