package com.cbw.book.controller;

import ch.qos.logback.core.util.StringUtil;
import com.cbw.book.model.UserInfo;
import com.cbw.book.service.UserService;
import constant.Constants;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @RequestMapping("/login")
    public Boolean login(String name, String password, HttpSession session){
        if(!StringUtils.hasLength(name)||!StringUtils.hasLength(password)){
            return false;
        }
        UserInfo userInfo = userService.queryUserInfoByName(name);
        if (userInfo == null){
            return false;
        }
        if(password.equals(userInfo.getPassword())){
            session .setAttribute(Constants.SESSION_USER_KEY,userInfo);
            return true;
        }

        //没链接数据库
//        if("admin".equals(name)&&"admin".equals(password)){
//            session.setAttribute("username",name);
//            return true;
//        }
        return false;
    }
}
