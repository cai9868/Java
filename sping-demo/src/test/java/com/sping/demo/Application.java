package com.sping.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication  //带上这个注解的 才是启动类哈 启动这个 才是启动服务
public class Application {
    public static void main(String[] args) {
       SpringApplication.run(Application.class,args);
    }
}
