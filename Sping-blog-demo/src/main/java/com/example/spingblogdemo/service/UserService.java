package com.example.spingblogdemo.service;

import com.example.spingblogdemo.pojo.request.UserLoginRequest;
import com.example.spingblogdemo.pojo.response.UserInfoResponse;
import com.example.spingblogdemo.pojo.response.UserLoginResponse;
import jakarta.validation.constraints.NotNull;


public interface UserService  {
    UserLoginResponse checkpassword(UserLoginRequest userLoginRequest);

    UserInfoResponse getUserInfo(@NotNull(message = "userId不能为空") Integer userId);

    UserInfoResponse getAuthorInfo(@NotNull(message = "blogId不能为空") Integer blogId);
}
