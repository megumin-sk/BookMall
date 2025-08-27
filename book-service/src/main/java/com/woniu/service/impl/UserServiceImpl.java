package com.woniu.service.impl;

import cn.hutool.crypto.digest.DigestUtil;
import com.nimbusds.jose.JOSEException;
import com.woniu.entity.User;
import com.woniu.mapper.UserMapper;
import com.woniu.service.UserService;
import com.woniu.service.utils.JwtUtil;
import com.woniu.util.ConstantUtil;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Service("userService")
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private RedisTemplate stringRedisTemplate;

    @Override
    public ResponseUtil queryAll() {
        List<User> users = userMapper.queryAll();
        return ResponseUtil.get(ResponseEnum.OK,users);
    }

    @Override
    public ResponseUtil login(String username, String password) throws JOSEException {
        User user = userMapper.queryByName(username);
        if (user == null){
            return ResponseUtil.get(ResponseEnum.USER_NOT_EXIST);
        }else if(!DigestUtil.md5Hex(password).equals(user.getPassword())){
            return ResponseUtil.get(ResponseEnum.USER_PASSWORD_ERROR);
        }else{
            user.setPassword(null);
            HashMap<Object, Object> map = new HashMap<>();
            map.put("username",username);
            map.put("id",user.getId());
            String token = JwtUtil.getToken(map);
            HashMap<String, Object> resultMap = new HashMap<>();
            resultMap.put("token",token);
            resultMap.put("user",user);
            stringRedisTemplate.opsForValue().set(ConstantUtil.REDIS_JWT_KEY + user.getId(),token,60, TimeUnit.MINUTES);
            return ResponseUtil.get(ResponseEnum.OK,resultMap);
        }
    }
}
