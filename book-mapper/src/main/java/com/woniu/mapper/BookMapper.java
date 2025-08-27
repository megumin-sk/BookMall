package com.woniu.mapper;

import com.woniu.entity.Book;
import com.woniu.entity.Cart;

import java.util.List;

public interface BookMapper {
    List<Book> queryAll();
    Book queryById(Integer id);
    Integer update(Book book);
    List<Book> queryByIds(List<Integer> ids);
    Integer batchUpdateBuyCount(List<Cart> list);
}
