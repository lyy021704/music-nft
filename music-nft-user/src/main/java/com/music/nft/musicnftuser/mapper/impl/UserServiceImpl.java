package com.music.nft.musicnftuser.mapper.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.music.nft.common.result.BusinessException;
import com.music.nft.common.result.R;
import com.music.nft.musicnftuser.dto.UserLoginDTO;
import com.music.nft.musicnftuser.dto.UserRegisterDTO;
import com.music.nft.musicnftuser.entity.User;
import com.music.nft.musicnftuser.mapper.UserMapper;
import com.music.nft.musicnftuser.service.UserService;
import com.music.nft.user.util.JwtUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtUtil jwtUtil;

    // BCrypt 密码加密器(Spring 提供，安全可靠)
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    /**
     * 用户注册逻辑
     */
    @Override
    public R<Void> register(UserRegisterDTO dto) {
        // 1. 校验用户名是否已存在
        LambdaQueryWrapper<User> usernameWrapper = new LambdaQueryWrapper<>();
        usernameWrapper.eq(User::getUsername, dto.getUsername());
        User existUserByUsername = userMapper.selectOne(usernameWrapper);
        if (existUserByUsername != null) {
            throw new BusinessException(400, "用户名已存在");
        }

        // 2. 校验手机号是否已存在
        LambdaQueryWrapper<User> phoneWrapper = new LambdaQueryWrapper<>();
        phoneWrapper.eq(User::getPhone, dto.getPhone());
        User existUserByPhone = userMapper.selectOne(phoneWrapper);
        if (existUserByPhone != null) {
            throw new BusinessException(400, "手机号已注册");
        }

        // 3. 密码加密(BCrypt 算法，不可逆，每次加密结果不同)
        String encryptedPassword = passwordEncoder.encode(dto.getPassword());

        // 4. 构建 User 实体，插入数据库
        User user = new User();
        BeanUtils.copyProperties(dto, user); // 复制 DTO 中的 username、phone 到实体
        user.setPassword(encryptedPassword); // 设置加密后的密码
        user.setStatus(1); // 默认为正常状态

        userMapper.insert(user);

        // 5. 返回成功结果
        return R.success();
    }

    /**
     * 用户登录逻辑
     */
    @Override
    public R<String> login(UserLoginDTO dto) {
        // 1. 根据用户名查询用户
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername, dto.getUsername());
        User user = userMapper.selectOne(wrapper);
        if (user == null) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 2. 校验账号状态(是否禁用)
        if (user.getStatus() == 0) {
            throw new BusinessException(401, "账号已禁用，请联系管理员");
        }

        // 3. 校验密码(对比前端传入的明文密码与数据库中的加密密码)
        boolean passwordMatch = passwordEncoder.matches(dto.getPassword(), user.getPassword());
        if (!passwordMatch) {
            throw new BusinessException(401, "用户名或密码错误");
        }

        // 4. 生成 JWT Token(包含用户 ID)
        String token = jwtUtil.generateToken(user.getId());

        // 5. 返回 Token(前端后续请求需携带此 Token)
        return R.success(token);
    }
}