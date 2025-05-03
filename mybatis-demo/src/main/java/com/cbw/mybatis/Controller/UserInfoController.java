package com.cbw.mybatis.Controller;

import com.cbw.mybatis.model.UserInfo;
import com.cbw.mybatis.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/user")
@RestController
public class UserInfoController {
    @Autowired
    private UserService userService;

    @RequestMapping("/getAllUser")
    public List<UserInfo> getAllUser(){
        return userService.getAllUser();
    }
    @RequestMapping("/getAllById")
    public UserInfo getAllUserById(Integer id){
        return userService.getAllById(id);
    }


}
