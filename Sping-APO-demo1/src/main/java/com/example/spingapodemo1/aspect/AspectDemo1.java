package com.example.spingapodemo1.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
@Slf4j
@Aspect
@Component
@Order(3)
public class AspectDemo1 {
    @Pointcut("execution(* com.example.spingapodemo1.controller.*.*(..))")
    public void pt(){};

//    @Around("pt()")
//    public Object recordTime(ProceedingJoinPoint pjp) throws Throwable {
//       log.info("目标方法执行前...");
//        //执⾏原始⽅法
//        Object result = pjp.proceed();
//
//
//        log.info("目标方法执行后...");
//        return result;
//    }
    @Before("pt()")
    public void dobefore(){
        log.info("dobefore");
    }
    @After("pt()")
    public void doAfter(){
        log.info("doAfter");
    }
//    @AfterReturning("pt()")
//    public void doAfterReturn(){
//        log.info("doAfterReturn");
//    }
//    @AfterThrowing("pt()")
//    public void doAfterThrow(){
//        log.info("doAfterThrow");
//    }

}
