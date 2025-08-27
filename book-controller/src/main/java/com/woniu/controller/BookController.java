package com.woniu.controller;

import com.woniu.service.BookService;
import com.woniu.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book")
@CrossOrigin
public class BookController {
    @Autowired
    private BookService bookService;
    @GetMapping("/queryAll")
    public ResponseUtil queryAll(){
        return bookService.queryAll();
    }

    @GetMapping("/queryById/{id}")
    public ResponseUtil queryById(@PathVariable("id") Integer id){
        return bookService.queryById(id);
    }

}
