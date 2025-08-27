package com.woniu.service.impl;

import com.woniu.entity.Book;
import com.woniu.mapper.BookMapper;
import com.woniu.service.BookService;
import com.woniu.util.ConstantUtil;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

@Service("bookService")
public class BookServiceImpl implements BookService {
    @Autowired
    private BookMapper bookMapper;
    @Autowired
    private RedisTemplate redisTemplateInit;
    @Override
    public ResponseUtil queryAll() {
        List<Book> bookList = new ArrayList<>();
        //缓存,先查缓存中是否有
        Map<String,Book> map = redisTemplateInit.opsForHash().entries(ConstantUtil.REDIS_BOOK_INDEX);
        if (map.isEmpty()){
            bookList = bookMapper.queryAll();
            Map<String,Book> bookMap = bookList.stream().collect(Collectors.toMap(
                    e -> ConstantUtil.REDIS_BOOK_DETAIL + e.getId()
                    ,e -> e
            ));
            redisTemplateInit.opsForHash().putAll(ConstantUtil.REDIS_BOOK_INDEX, bookMap);
        }else {
            bookList.addAll(map.values());
        }
        return bookList.size() > 0 ? ResponseUtil.get(ResponseEnum.BOOK_QUERY_OK,bookList) : ResponseUtil.get(ResponseEnum.BOOK_QUERY_ERROR);
    }

    @Override
    public ResponseUtil queryById(Integer id) {
        String bookId = ConstantUtil.REDIS_BOOK_SINGLE + id;
        // 1. 先从 Redis 查询
        Book book = (Book) redisTemplateInit.opsForValue().get(bookId);

        // 2. 缓存没有
        if (book == null) {
            // 从数据库查询
            book = bookMapper.queryById(id);
            // 写入缓存，并设置30秒过期
            if (book != null) {
                redisTemplateInit.opsForValue().set(bookId, book, 30, TimeUnit.SECONDS);
            }else{
                redisTemplateInit.opsForValue().set(bookId,new Book(),1, TimeUnit.MINUTES);
            }
        }

        // 3. 根据最终的查询结果返回
        return book != null ? ResponseUtil.get(ResponseEnum.BOOK_QUERY_OK, book) : ResponseUtil.get(ResponseEnum.BOOK_QUERY_ERROR);
    }

    @Override
    public ResponseUtil update(Integer id) {
        return null;
    }
}
