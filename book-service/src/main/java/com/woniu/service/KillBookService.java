package com.woniu.service;

import com.woniu.entity.KillBook;
import com.woniu.util.ResponseUtil;

public interface KillBookService {
    ResponseUtil addKillBook(KillBook killBook);
    ResponseUtil queryAll();
    ResponseUtil queryById(Integer id);
    ResponseUtil startKill(Integer id);
    ResponseUtil queryByOrderNum(String orderNum);
}

