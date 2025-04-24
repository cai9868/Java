package com.sping.demo;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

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
    @RequestMapping("/r6")
    public String r6(@RequestParam("time")String createtime){
        return "接收参数"+createtime;
    }
    @RequestMapping("/r7")
    public String r7(String[] array ){
        return Arrays.toString(array);
    }
    @RequestMapping("/r8")
    public String r8(@RequestParam List<Integer> list){
        return "接收参数"+list;
    }
}
