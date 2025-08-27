package com.woniu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname KillOrder
 * @Description TODO
 * @Date 2025/4/16 10:22
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class KillOrder implements Serializable {
    private String killOrderNum;
    private Integer userId;
    private Integer addressId;
    private BigDecimal price;
    private Integer killNum;
    private Date createTime;
    private Integer bookId;
    private String status;//'订单状态：1: 待付款  2:已付款  3: 已收货  4:已取消   5: 已完成',
}
