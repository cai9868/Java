package com.example.spingblogdemo.service;

import com.example.spingblogdemo.pojo.request.UserLoginRequest;
import com.example.spingblogdemo.pojo.response.UserLoginResponse;
import com.example.spingblogdemo.service.impl.UserServiceImpl;
import org.springframework.stereotype.Service;


public interface UserService  {
    UserLoginResponse checkpassword(UserLoginRequest userLoginRequest);
}
