package com.woniu.interceptor;

import com.alibaba.fastjson.JSONObject;
import com.woniu.service.utils.JwtUtil;
import com.woniu.util.ConstantUtil;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Component
@Slf4j
public class JWTInterceptor implements HandlerInterceptor {

    @Autowired
    private RedisTemplate<String, String> redisTemplateInit;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        response.setContentType("application/json;charset=utf-8");
        String token = request.getHeader("token");
        if (token == null) {
            log.error("token为空");
            response.getWriter().write(JSONObject.toJSONString(ResponseUtil.get(ResponseEnum.USER_PASSWORD_ERROR)));
            return false;
        }
        try {
            boolean flag = JwtUtil.verifyJwt(token);
            if (!flag) {
                log.error("token异常");
                response.getWriter().write(JSONObject.toJSONString(ResponseUtil.get(ResponseEnum.USER_PASSWORD_ERROR)));
                return false;
            }
        } catch (Exception e) {
            log.error("token失效", e);
            response.getWriter().write(JSONObject.toJSONString(ResponseUtil.get(ResponseEnum.USER_PASSWORD_ERROR)));
            return false;
        }

        Map<String, Object> payload = JwtUtil.getPayload(token);
        Object userId = payload.get("id");
        String redisKey = ConstantUtil.REDIS_JWT_KEY + userId;
        Object redisToken = redisTemplateInit.opsForValue().get(redisKey);

        if (redisToken == null || !token.equals(redisToken)) {
            log.error("token过期");
            response.getWriter().write(JSONObject.toJSONString(ResponseUtil.get(ResponseEnum.USER_PASSWORD_ERROR)));
            return false;
        }

        // 使用统一的key进行续期
        redisTemplateInit.expire(redisKey, 60, TimeUnit.MINUTES);

        return true;
    }
}