package com.music.nft.musicnftuser.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.music.nft.musicnftuser.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * 用户 Mapper 接口(MyBatis-Plus 自动实现基础 CRUD)
 */
@Mapper // 标记为 Mapper 接口，MyBatis-Plus 自动扫描
public interface UserMapper extends BaseMapper<User> {
    // 如需自定义 SQL(如复杂查询)，可在此添加方法，在 XML 中实现
}