package com.example.spingblogdemo.common.util;

import lombok.val;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;

import java.nio.charset.StandardCharsets;
import java.util.Dictionary;
import java.util.UUID;

public class SecurityUtil {
//    加密
//    md5(盐值+明文)
//    返回的是 盐值+md5(盐值+明文)
    public static String encrpt(String password) {
        String salt = UUID.randomUUID().toString().replace("-", "");
        String securityPassword = DigestUtils.md5DigestAsHex((salt+password).getBytes(StandardCharsets.UTF_8));
        return salt+securityPassword;
    }
    //解密
    public static Boolean verify(String inputpassword , String sqpassword) {
        if (!StringUtils.hasLength(inputpassword)){
            return false;
        }
        if (sqpassword.length()!=64||sqpassword==null){
            return false;
        }
        String salt =sqpassword.substring(0,32);
        String securityPassword = DigestUtils.md5DigestAsHex((salt+inputpassword).getBytes(StandardCharsets.UTF_8));
        return sqpassword.equals(salt+securityPassword);

    }

}
