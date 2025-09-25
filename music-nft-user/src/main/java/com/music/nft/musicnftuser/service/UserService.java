package com.music.nft.musicnftuser.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.music.nft.common.result.R;
import com.music.nft.musicnftuser.dto.UserLoginDTO;
import com.music.nft.musicnftuser.dto.UserRegisterDTO;
import com.music.nft.musicnftuser.entity.User;

/**
 * 用户服务接口(继承 MyBatis-Plus 的 IService，提供基础 CRUD)
 */
public interface UserService extends IService<User> {
    /**
     * 用户注册
     * @param dto 注册请求参数
     * @return 注册结果(成功/失败)
     */
    R<Void> register(UserRegisterDTO dto);

    /**
     * 用户登录
     * @param dto 登录请求参数
     * @return 登录结果(包含 Token)
     */
    R<String> login(UserLoginDTO dto);
}