package com.woniu.entity;

import com.alibaba.fastjson.annotation.JSONField;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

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
@Document(indexName = "t_book")
public class Book implements Serializable {
    @Id
    @ApiModelProperty(value = "编号")
    private Integer id;//
    @Field(type = FieldType.Text)
    @ApiModelProperty(value = "图书名称")
    private String name;//'',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "图书类型")
    private Integer typeId;// '，外键',
    @Field(type = FieldType.Text)
    @ApiModelProperty(value = "出版社")
    private String provider;//'',
    @Field(type = FieldType.Text)
    @ApiModelProperty(value = "作者")
    private String author;//'',
    @Field(type = FieldType.Double)
    @ApiModelProperty(value = "单价")
    private BigDecimal price;//'',
    @Field(type = FieldType.Text)
    @ApiModelProperty(value = "描述")
    private String detail;// '',
    @Field(type = FieldType.Text)
    @ApiModelProperty(value = "图书图片")
    private String imgSrc;//'',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "收藏量")
    private Integer collectionCount;//'',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "库存")
    private Integer storeCount;//'库存',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "购买量")
    private Integer buyCount;//'购买量',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "点击量")
    private Integer readCount;//'点击量',
    @Field(type = FieldType.Date)
    @ApiModelProperty(value = "创建时间")
    @JSONField(format = "yyyy-MM-dd") // fastjson的注解
    private Date createTime;//'创建时间',
    @Field(type = FieldType.Integer)
    @ApiModelProperty(value = "状态：1下架   2 上架")
    private Integer status;//'状态：1下架   2 上架',
}

