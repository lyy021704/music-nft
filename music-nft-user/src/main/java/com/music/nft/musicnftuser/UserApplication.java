package com.music.nft.musicnftuser;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * 用户服务启动类
 */
@SpringBootApplication
@MapperScan("com.music.nft.musicnftuser.mapper") // 扫描 Mapper 接口，确保数据库操作接口被识别
@ComponentScan("com.music.nft") // 扫描所有子模块的组件（包括 common 模块的响应体、异常类，user 模块的 Service/Controller 等）
public class UserApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserApplication.class, args);
        System.out.println("用户服务启动成功!访问地址: http://localhost:8081");
    }
}