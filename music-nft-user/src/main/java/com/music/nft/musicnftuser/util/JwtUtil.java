package com.music.nft.user.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.extern.slf4j.Slf4j;
import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Date;

/**
 * JWT 工具类(生成、解析 Token)
 */
@Component
@Slf4j
public class JwtUtil {
    // 从配置文件读取密钥
    @Value("${jwt.secret}")
    private String secret;

    // 从配置文件读取过期时间
    @Value("${jwt.expire}")
    private Long expire;

    /**
     * 生成 Token(根据用户 ID)
     * @param userId 用户 ID
     * @return Token 字符串
     */
    public String generateToken(@NotNull Long userId) {
        // 设置 Token 过期时间
        Date expireDate = new Date(System.currentTimeMillis() + expire);
        // 生成 Token
        return Jwts.builder()
                .setSubject(userId.toString()) // 设置主题(存储用户 ID)
                .setExpiration(expireDate) // 设置过期时间
                .signWith(SignatureAlgorithm.HS256, secret) // 签名算法 + 密钥
                .compact();
    }

    /**
     * 解析 Token，获取用户 ID
     * @param token Token 字符串
     * @return 用户 ID
     */
    public Long getUserIdFromToken(String token) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(secret) // 用密钥解析
                    .parseClaimsJws(token)
                    .getBody();
            // 从主题中获取用户 ID 并转换为 Long
            return Long.valueOf(claims.getSubject());
        } catch (Exception e) {
            log.error("解析 Token 失败:{}", e.getMessage());
            throw new RuntimeException("Token 无效或已过期");
        }
    }

    /**
     * 验证 Token 是否有效(未过期 + 签名正确)
     * @param token Token 字符串
     * @return true=有效,false=无效
     */
    public boolean validateToken(String token) {
        try {
            Jwts.parser().setSigningKey(secret).parseClaimsJws(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}