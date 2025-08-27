package com.woniu.mapper;

import com.woniu.entity.User;

import java.util.List;

public interface UserMapper {
    List<User> queryAll();
    User queryById(Integer id);
    User queryByName(String username);
}
