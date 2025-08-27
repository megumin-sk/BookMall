package com.woniu.entity;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname Book
 * @Description TODO
 * @Date 2025/8/12 16:50
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Book implements Serializable {
    @ApiModelProperty(value = "编号")
    private Integer id;//
    @ApiModelProperty(value = "图书名称")
    private String name;//'',
    @ApiModelProperty(value = "图书类型")
    private Integer typeId;// '，外键',
    @ApiModelProperty(value = "出版社")
    private String provider;//'',
    @ApiModelProperty(value = "作者")
    private String author;//'',
    @ApiModelProperty(value = "单价")
    private BigDecimal price;//'',
    @ApiModelProperty(value = "描述")
    private String detail;// '',
    @ApiModelProperty(value = "图书图片")
    private String imgSrc;//'',
    @ApiModelProperty(value = "收藏量")
    private Integer collectionCount;//'',
    @ApiModelProperty(value = "库存")
    private Integer storeCount;//'库存',
    @ApiModelProperty(value = "购买量")
    private Integer buyCount;//'购买量',
    @ApiModelProperty(value = "点击量")
    private Integer readCount;//'点击量',
    @ApiModelProperty(value = "创建时间")
    @JSONField(format = "yyyy-MM-dd") // fastjson的注解
    private Date createTime;//'创建时间',
    @ApiModelProperty(value = "状态：1下架   2 上架")
    private Integer status;//'状态：1下架   2 上架',
}
