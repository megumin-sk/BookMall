package com.woniu.service;

import com.nimbusds.jose.JOSEException;
import com.woniu.util.ResponseUtil;

public interface UserService {
    ResponseUtil queryAll();
    ResponseUtil login(String username, String password) throws JOSEException;
}
