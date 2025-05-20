package com.example.spingblogdemo.common.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Map;

@Slf4j
public class JwtUtils {
    //生成密钥的 Base64 编码字符串
    private static String SECRET_STRING ="eYebkZKuAQHKnq0y38eIS3z1PP1CGP6KTJxH3GPfp0Y=";
    //将其转化为 Key 对象，采用 HMAC-SHA 算法进行对称签名
    private static Key key = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));

    public static String genToken(Map<String, Object> claims) {
        String compact= Jwts.builder()
                //payload载荷信息，优化建议：添加过期时间
                .setClaims(claims)
                //Signature签名
                .signWith(key)
                //拼接
                .compact();
        return compact;
    }
    public static Claims parse(String token) {
        if(!StringUtils.hasLength(token)) {
            return null;
        }
        //通过 parserBuilder 配置签名密钥。
        JwtParser build = Jwts.parserBuilder().setSigningKey(key).build();
        Claims claims = null;
        try {
            //提取 Payload 部分
            claims = build.parseClaimsJws(token).getBody();
        }catch (Exception e) {
            log.error("token解析失败，token:{}",token);
        }
        return claims;
    }
}
