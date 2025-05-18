package com.example.spingblogdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.spingblogdemo.common.exception.BlogException;
import com.example.spingblogdemo.common.util.JwtUtils;
import com.example.spingblogdemo.mapper.UserInfoMapper;
import com.example.spingblogdemo.pojo.dataobject.UserInfo;
import com.example.spingblogdemo.pojo.request.UserLoginRequest;
import com.example.spingblogdemo.pojo.response.UserLoginResponse;
import com.example.spingblogdemo.service.BlogService;
import com.example.spingblogdemo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Override
    public UserLoginResponse checkpassword(UserLoginRequest userLoginRequest) {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserInfo::getUsername,userLoginRequest.getUsername())
                .eq(UserInfo::getDeleteFlag,0);
        UserInfo userInfo = userInfoMapper.selectOne(queryWrapper);
        if(userInfo==null){
            throw new BlogException("用户不存在");
        }
        if(!userLoginRequest.getPassword().equals(userInfo.getPassword())){
            throw new BlogException("用户密码错误");
        }
        Map<String,Object> map = new HashMap<>();
        map.put("id",userInfo.getId());
        map.put("username",userInfo.getUsername());
        String token = JwtUtils.genToken(map);

        return new UserLoginResponse(userInfo.getId(),token);
    }
}
