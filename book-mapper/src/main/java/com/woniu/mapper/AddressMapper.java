package com.woniu.mapper;

import com.woniu.entity.Address;

import java.util.List;

public interface AddressMapper {
    List<Address> queryById(Integer id);
}
