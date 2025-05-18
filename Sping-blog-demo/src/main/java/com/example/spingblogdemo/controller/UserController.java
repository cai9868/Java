package com.example.spingblogdemo.controller;

import com.example.spingblogdemo.pojo.request.UserLoginRequest;
import com.example.spingblogdemo.pojo.response.UserLoginResponse;
import com.example.spingblogdemo.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @RequestMapping("/login")
    public UserLoginResponse login(@RequestBody @Validated UserLoginRequest userLoginRequest) {
        log.info("用户登录，用户名："+UserLoginResponse.class.getName());
        return userService.checkpassword(userLoginRequest);
    }

}
