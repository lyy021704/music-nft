package com.music.nft.musicnftuser.dto;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;

/**
 * 用户登录请求 DTO
 */
@Data
public class UserLoginDTO {
    // 用户名(登录账号)
    @NotBlank(message = "用户名不能为空")
    private String username;

    // 密码
    @NotBlank(message = "密码不能为空")
    @Length(min = 8, message = "密码长度不能少于 8 位")
    private String password;

}