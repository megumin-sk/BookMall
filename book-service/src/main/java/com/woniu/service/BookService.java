package com.woniu.service;

import com.woniu.util.ResponseUtil;

public interface BookService {
    ResponseUtil queryAll();
    ResponseUtil queryById(Integer id);
    ResponseUtil update(Integer id);
}
