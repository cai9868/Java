package com.example.spingblogdemo;

import io.jsonwebtoken.JwtParser;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Encoders;
import io.jsonwebtoken.security.Keys;
import lombok.val;
import org.junit.jupiter.api.Test;

import java.beans.Encoder;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;

public class Jwttest {
    @Test
    void genToken(){
        Key key = Keys.hmacShaKeyFor("eYebkZKuAQHKnq0y38eIS3z1PP1CGP6KTJxH3GPfp0Y=".getBytes(StandardCharsets.UTF_8));
//        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        Map<String ,Object> claims = new HashMap<>();
        claims.put("id","1");
        claims.put("name","zhangsan");
        String compact= Jwts.builder()
                .setClaims(claims)
                .signWith(key)
                .compact();
        System.out.println(compact);

        JwtParser build = Jwts.parserBuilder().setSigningKey(key).build();
        System.out.println(build.parse(compact).getBody());
    }
    @Test
    void genToken2(){
        Key key = Keys.secretKeyFor(SignatureAlgorithm.HS256);
        String encode = Encoders.BASE64.encode(key.getEncoded());
        System.out.println(encode);
    }

}
