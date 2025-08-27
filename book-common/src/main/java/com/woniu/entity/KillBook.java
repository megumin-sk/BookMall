package com.woniu.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.springframework.format.annotation.DateTimeFormat;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * @Classname KillGood
 * @Description TODO
 * @Date 2025/4/16 10:24
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class KillBook implements Serializable {
      private Integer id;
      private Integer bookId;
      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
      @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
      private Date startTime; // 秒杀开始时间
      @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss")
      @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
      private Date endTime; // 秒杀结束时间
      private Integer killNum; // 秒杀数量
      private BigDecimal oldPrice;
      private BigDecimal discountPrice; // 打折后价格
      private Integer status;// '0:秒杀结束，1：正在秒杀',
      private String imgSrc; // 秒杀商品图片地址
      private String bookName;
      private String provider; // 出版社
}
