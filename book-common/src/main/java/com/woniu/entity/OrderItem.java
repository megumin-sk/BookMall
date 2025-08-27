package com.woniu.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname OrderItem
 * @Description TODO
 * @Date 2025/4/16 10:33
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem implements Serializable {
    private Integer id;//
    private Integer bookId;//'图书外键',
    private String  bookName;// '图书名称',
    private BigDecimal price;// '单价',
    private Integer buyCount;//'购买数量',
    private BigDecimal sumPrice;// '小计金额',
    private String orderId;// '订单id，属于哪一个订单',
    private Date createTime;//'创建时间',

}
