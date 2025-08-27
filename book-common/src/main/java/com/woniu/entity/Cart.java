package com.woniu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname Cart
 * @Description TODO
 * @Date 2025/5/26 16:07
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Cart implements Serializable {
    private Integer id;// '主键',
    private Integer userId; // 用户id
    private Integer bookId; // 书籍id
    private Integer buyNum; // 购买数量
    private Integer status; // 是否下单
    private Date createTime; // 创建时间
    private String imgSrc;//'',
    private String name;//'',
    private BigDecimal price;//'',
    private Integer storeCount;//'库存',
    private Integer buyCount;//'购买量',

}
