package com.example.spingapodemo1.controller;

import com.example.spingapodemo1.aspect.MyAspect;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RequestMapping("/test")
@RestController
public class TestController {
    @RequestMapping("/t1")
    public Integer t1(){
        log.info("t1");
        int a = 1/0;

        return 1;
    }
    @MyAspect
    @RequestMapping("/t2")
    public boolean t2(){
        log.info("t2");

        return true;
    }
    @RequestMapping("/t3")
    public String  t3(){
        log.info("t3");

        return "t3";
    }
}
