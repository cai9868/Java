package com.cbw.book.service;

import com.cbw.book.Mapper.UserMapper;
import com.cbw.book.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    public UserInfo queryUserInfoByName(String name) {
        return userMapper.queryUserByName(name);
    }
}
