package com.music.nft.musicnftuser.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户实体类(与数据库 user 表对应)
 */
@Data
@TableName("user") // 指定数据库表名
public class User {
    // 主键(自增)
    @TableId(type = IdType.AUTO)
    private Long id;

    // 用户名(唯一)
    private String username;

    // 手机号(唯一)
    private String phone;

    // 邮箱
    private String email;

    // 加密后的密码
    private String password;

    // 钱包地址
    private String walletAddress;

    // 头像 URL
    private String avatar;

    // 账号状态(1=正常,0=禁用)
    private Integer status;

    // 创建时间(自动填充)
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    // 更新时间(自动填充)
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

}