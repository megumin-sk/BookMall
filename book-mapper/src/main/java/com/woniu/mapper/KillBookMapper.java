package com.woniu.mapper;

import com.woniu.entity.KillBook;
import com.woniu.entity.KillOrder;

import java.util.List;

public interface KillBookMapper {
    Integer addKillBook(KillBook killBook);
    List<KillBook> queryAll();
    Integer addKillOrder(KillOrder killOrder);
    KillOrder queryByKillNum(String killOrderNum);
}
