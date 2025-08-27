package com.woniu.controller;

import com.woniu.entity.KillBook;
import com.woniu.service.KillBookService;
import com.woniu.util.ResponseUtil;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/kill")
@CrossOrigin
public class KillBookController {
    @Resource
    private KillBookService killBookService;

    @PostMapping
    public ResponseUtil addKillBook(@RequestBody KillBook killBook){
        return killBookService.addKillBook(killBook);
    }

    @GetMapping("/queryAll")
    public ResponseUtil queryAll(){
        return killBookService.queryAll();
    }

    @GetMapping("/queryById/{bookId}")
    public ResponseUtil queryById(@PathVariable("bookId") Integer id){
        return killBookService.queryById(id);
    }

    @GetMapping("/startKill/{bookId}")
    public ResponseUtil startKill(@PathVariable("bookId") Integer bookId){
        return killBookService.startKill(bookId);
    }

    @GetMapping("/queryByOrderNum/{orderNum}")
    public ResponseUtil queryByOrderNum(@PathVariable("orderNum") String orderNum){
        return killBookService.queryByOrderNum(orderNum);
    }
}
