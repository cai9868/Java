package com.example.spingapodemo1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;
@Slf4j
@Aspect
@Component
public class AspectDemo1 {
    @Around("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
       log.info("目标方法执行前...");
        //执⾏原始⽅法
        Object result = pjp.proceed();


        log.info("目标方法执行后...");
        return result;
    }
    @Before("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public void dobefore(){
        log.info("dobefore");
    }
    @After("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public void doAfter(){
        log.info("doAfter");
    }
    @AfterReturning("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public void doAfterReturn(){
        log.info("doAfterReturn");
    }
    @AfterThrowing("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public void doAfterThrow(){
        log.info("doAfterThrow");
    }

}
