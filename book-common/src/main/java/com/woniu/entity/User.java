package com.woniu.entity;

import lombok.*;

import java.io.Serializable;
import java.util.Date;

/**
 * @Classname User
 * @Description TODO
 * @Date 2025/8/12 11:19
 * @Created by pc
 */
@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class User implements Serializable {

    private Integer id;

    private String username;// '帐 号',

    private String password;//'密码',

    private String nickName;// '昵称',

    private String realName;//'真实姓名',

    private String mobile;//'手机号',

    private String email;// '邮箱',

    private Date createTime;// '创建时间',

    private Integer status;//'状态  1正常  2锁定',

    private String salt;
}
