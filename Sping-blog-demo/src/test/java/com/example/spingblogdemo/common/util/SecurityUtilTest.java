package com.example.spingblogdemo.common.util;

import org.junit.jupiter.api.Test;
import org.springframework.util.DigestUtils;

import static org.junit.jupiter.api.Assertions.*;

class SecurityUtilTest {

    @Test
    void verify() {
        String encrypt = SecurityUtil.encrpt("123456");
        System.out.println(encrypt);
        boolean verify = SecurityUtil.verify("123456",encrypt);
        System.out.println(verify);
    }
}