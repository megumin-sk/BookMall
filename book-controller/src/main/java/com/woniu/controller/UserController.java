package com.woniu.controller;

import com.nimbusds.jose.JOSEException;
import com.woniu.entity.User;
import com.woniu.service.UserService;
import com.woniu.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;
    @GetMapping("/queryAll")
    public ResponseUtil queryAll() {
        return userService.queryAll();
    }

    @PostMapping("/login")
    public ResponseUtil login(@RequestBody User user) throws JOSEException {
        return userService.login(user.getUsername(), user.getPassword());
    }
}
