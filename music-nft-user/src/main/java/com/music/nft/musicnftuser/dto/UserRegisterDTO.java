package com.music.nft.musicnftuser.dto;

import lombok.Data;
import org.hibernate.validator.constraints.Length;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

/**
 * 用户注册请求 DTO
 */
@Data
public class UserRegisterDTO {
    // 用户名:非空,长度 3-20 位
    @NotBlank(message = "用户名不能为空")
    @Length(min = 3, max = 20, message = "用户名长度需在 3-20 位之间")
    private String username;

    // 密码:非空,至少 8 位,包含字母和数字
    @NotBlank(message = "密码不能为空")
    @Pattern(regexp = "^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{8,}$", message = "密码至少 8 位,需包含字母和数字")
    private String password;

    // 手机号:非空,11 位中国大陆手机号
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "请输入有效的手机号")
    private String phone;

}