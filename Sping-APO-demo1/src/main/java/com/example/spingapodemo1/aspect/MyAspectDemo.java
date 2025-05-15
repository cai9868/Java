package com.example.spingapodemo1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;
@Slf4j
@Aspect
@Component
public class MyAspectDemo {

    @Around("@annotation(com.example.spingapodemo1.aspect.MyAspect)")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
       log.info("目标方法执行前...");
        //执⾏原始⽅法
        Object result = pjp.proceed();


        log.info("目标方法执行后...");
        return result;
    }
}
