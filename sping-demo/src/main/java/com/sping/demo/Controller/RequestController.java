package com.sping.demo.Controller;

import com.sping.demo.model.UserInfo;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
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
    //上传文件
    @RequestMapping("/r12")
    public String r12(MultipartFile file) throws IOException {
        System.out.println(file.getOriginalFilename());
        //文件上传
        file.transferTo(new File("D:\\temp\\"+file.getOriginalFilename()));
        return "文件上传成功";
    }
    @RequestMapping("/r13")
    public String r13(HttpServletRequest request){
        Cookie[] cookies = request.getCookies();
        if(cookies!=null){
            for (Cookie cookie:cookies){
                System.out.println(cookie.getName()+":"+cookie.getValue());
            }
        }
        return "返回cookie成功";
    }
    @RequestMapping("/r14")
    public String r14(@CookieValue String java){
        return "从cookie获取java的值"+java;
    }
    //存储session
    @RequestMapping("/r15")
    public String setSession(HttpServletRequest request){
        HttpSession session = request.getSession(true);
        //默认存储在内存中
        session.setAttribute("username","zhangsan");
        session.setAttribute("age","18");
        return "设置session成功";
    }
    //获取session
    @RequestMapping("/r16")
    public String getSession(HttpServletRequest request){
        HttpSession session = request.getSession(false);
        //默认存储在内存中
       if(session == null)
       {
           return "用户未登录";
       }else {
           String userename =(String) session.getAttribute("username");
           String age =(String) session.getAttribute("age");
           return "用户信息："+"username "+userename+"age "+age;
       }

    }
    //获取session
    @RequestMapping("/r17")
    public String getSession2(HttpSession session){
        String username =(String) session.getAttribute("username");
        String age =(String) session.getAttribute("age");
        return "用户信息："+"username "+username+"age "+age;
    }
    //获取session
    @RequestMapping("/r18")
    public String getSession3(@SessionAttribute("username") String username,
                              @SessionAttribute("age") String age){
        return "用户信息："+"username "+username+"age "+age;
    }
    //获取信息
    @RequestMapping("/r19")
    public String getHeader(HttpServletRequest request){
        String userAgent = request.getHeader("User-Agent");
        return "从header中获取userAgent:"+ userAgent;
    }
    @RequestMapping("/r20")
    public String getHeader2(@RequestHeader("User-Agent")  String userAgent){
        return "从header中获取userAgent:"+ userAgent;
    }
}
