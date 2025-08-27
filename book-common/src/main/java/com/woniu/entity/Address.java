package com.woniu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

/**
 * @Classname Address
 * @Description TODO
 * @Date 2025/4/16 10:02
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Address implements Serializable {
     private Integer id;
     private String province;//省',
     private String city;//'市',
     private String area;//'区',
     private String detailAddress;//'详细地址',
     private String tel;//电话',
     private String reciver;//收件人名称',
     private Integer userId;//'用户外键',
     private Integer status;//'状态：1正常  0禁用',
     private Integer defaultAddress;//'是否默认： 0非默认 1默认',
}
