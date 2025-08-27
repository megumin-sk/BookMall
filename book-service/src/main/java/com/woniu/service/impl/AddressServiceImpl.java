package com.woniu.service.impl;

import com.woniu.entity.Address;
import com.woniu.mapper.AddressMapper;
import com.woniu.service.AddressService;
import com.woniu.util.ResponseEnum;
import com.woniu.util.ResponseUtil;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

@Service("addressService")
public class AddressServiceImpl implements AddressService {

    @Resource
    private AddressMapper addressMapper;
    @Override
    public ResponseUtil queryById(Integer id) {
        List<Address> list = addressMapper.queryById(id);
        if (list.isEmpty()){
            return ResponseUtil.get(ResponseEnum.ADD_CART_SUCCESS);
        }else {
            return ResponseUtil.get(ResponseEnum.ADD_CART_FAIL,list);
        }
    }
}
