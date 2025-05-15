package com.example.spingapodemo1.controller;

import com.example.spingapodemo1.aspect.MyAspect;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
@Slf4j
@RequestMapping("/user")
public class UserController {
    @RequestMapping("/u1")
    public String u1(){
        log.info("u1");
        return "u1";
    }
    @MyAspect
    @RequestMapping("/u2")
    public String u2(){
        log.info("u2");
        return "u2";
    }
}
