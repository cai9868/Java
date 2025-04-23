package com.sping.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/request")
@RestController
public class RequestController {
    @RequestMapping("/r1")
    public String r1(String keyword){
        return "接收参数"+keyword;
    }
    @RequestMapping("/r2")
    public String r2(String username,String password){
        return "接收参数：username: "+ username +",password:"+password;
    }
    @RequestMapping("/r3")
    public String r3(Integer number){
        return "接收参数"+number;
    }
    @RequestMapping("/r4")
    public String r4(int number){
        return "接收参数"+number;
    }
    @RequestMapping("/r5")
    public String r5(UserInfo userInfo){
        return "接收参数: userInfo="+userInfo.toString();
    }
}
