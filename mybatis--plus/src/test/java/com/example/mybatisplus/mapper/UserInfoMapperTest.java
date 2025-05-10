package com.example.mybatisplus.mapper;

import com.example.mybatisplus.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class UserInfoMapperTest {
    @Autowired
    private UserInfoMapper userInfoMapper;
    @Test
    void insert() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("zhangsan");
        userInfo.setPassword("123456");
        userInfo.setAge(16);
        userInfo.setGender(1);
        userInfoMapper.insert(userInfo);
    }
    @Test
    void delete() {
        userInfoMapper.deleteById(1);

    }
    @Test
    void update() {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(2);
        userInfo.setUsername("lisi");
        userInfo.setPassword("123456");
        userInfo.setAge(16);
        userInfo.setGender(1);
        userInfoMapper.updateById(userInfo);
    }
    @Test
    void select() {
        UserInfo userInfo = userInfoMapper.selectById(1);
        System.out.println(userInfo);
    }

}