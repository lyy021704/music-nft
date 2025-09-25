package com.music.nft.musicnftuser.controller;

import com.music.nft.common.result.R;
import com.music.nft.musicnftuser.dto.UserLoginDTO;
import com.music.nft.musicnftuser.dto.UserRegisterDTO;
import com.music.nft.musicnftuser.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

/**
 * 用户控制器(暴露 HTTP 接口)
 */
@RestController
@RequestMapping("/api/user") // 接口统一前缀(便于后续网关路由)
@Validated // 开启参数校验(支持 @NotBlank、@Pattern 等注解)
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 用户注册接口
     * @param dto 注册请求参数(需校验)
     * @return 注册结果
     */
    @PostMapping("/register")
    public R<Void> register(@Valid @RequestBody UserRegisterDTO dto) {
        return userService.register(dto);
    }

    /**
     * 用户登录接口
     * @param dto 登录请求参数(需校验)
     * @return 登录结果(包含 Token)
     */
    @PostMapping("/login")
    public R<String> login(@Valid @RequestBody UserLoginDTO dto) {
        return userService.login(dto);
    }
}