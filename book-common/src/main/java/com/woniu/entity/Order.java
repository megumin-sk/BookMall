package com.woniu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname Order
 * @Description TODO
 * @Date 2025/4/16 10:29
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Order implements Serializable {
     private String orderNum;//'订单编号',
     private BigDecimal totalPrice;//'订单总价',
     private Integer userId;//'下单人，外键',
     private Integer addressId;//'收货地址',
     private Date createTime;//'下单时间',
     private Integer status;// '订单状态：1: 待付款  2:已付款  3: 已收货  4:已取消   5: 已完成',

}
