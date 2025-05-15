package com.example.spingapodemo1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
@Order(2)
public class AspectDemo2 {


    @Before("com.example.spingapodemo1.aspect.AspectDemo1.pt()")
    public void dobefore(){
        log.info("AspectDemo2 dobefore");
    }


    @After("com.example.spingapodemo1.aspect.AspectDemo1.pt()")
    public void doAfter(){
        log.info("AspectDemo2 doAfter");
    }

}
