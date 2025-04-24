package com.sping.demo;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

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
    //传递json
    @RequestMapping("/r9")
    public String r9(@RequestBody UserInfo userInfo){
        return userInfo.toString();
    }
    //从url中获取参数
    @RequestMapping("/r10/article/{ID}")
    public String r10(@PathVariable Integer ID){
        return "获取文章ID"+ ID;
    }
    //从url中获取多个参数
    @RequestMapping("/r11/article/{name}/{ID}")
    public String r11(@PathVariable  String name ,@PathVariable Integer ID){
        return "获取名字 "+ name +"  "+"获取文章ID "+ ID;
    }
}
