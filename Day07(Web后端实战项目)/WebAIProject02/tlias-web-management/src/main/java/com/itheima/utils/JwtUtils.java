package com.itheima.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

import java.util.Date;
import java.util.Map;

/**
 * JWT 工具类：造令牌 + 拆令牌
 * 密钥只存在于服务端这个类里，永不进令牌、永不回前端
 */
public class JwtUtils {

    // 密钥（"itheima" 的 base64 串）：生成和解析必须用同一把
    private static final String secretKey = "aXRoZWltYQ==";

    // 有效期：12 小时，换算成毫秒（3600*1000=1小时）；想改时长只动这里
    private static final long expirationTime = 12 * 3600 * 1000L;

    /**
     * 生成令牌：dataMap 里塞什么，将来解析就能取回什么
     */
    public static String generateJwt(Map<String, Object> dataMap) {
        return Jwts.builder()
                .signWith(SignatureAlgorithm.HS256, secretKey)          // 选章法+选章
                .addClaims(dataMap)                                     // 塞自定义载荷
                .setExpiration(new Date(System.currentTimeMillis() + expirationTime)) // 保质期=现在+12h
                .compact();                                             // 打包成三段式字符串
    }

    /**
     * 解析令牌：验章+拆包+取货；篡改/过期/格式烂都会抛异常，调用处要 try-catch
     */
    public static Claims parseJwt(String token) {
        return Jwts.parser()
                .setSigningKey(secretKey)      // 同一把密钥验章
                .parseClaimsJws(token)         // 解析并校验
                .getBody();                    // 取 payload（Claims 本质是 Map）
    }
}