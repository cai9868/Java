package com.cbw.mybatis.service;

import com.cbw.mybatis.mapper.UserInfoMapper;
import com.cbw.mybatis.model.UserInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;
    public  List<UserInfo> getAllUser() {
        return userInfoMapper.selectAll();
    }

    public UserInfo getAllById(Integer id) {
        return userInfoMapper.selectAllById(id);
    }


}
