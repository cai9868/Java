package com.cbw.mybatis.mapper;

import com.cbw.mybatis.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserInfoMapperTest {

    @Autowired
    private UserInfoMapper userInfoMapper;
    @Test
    void selectAll() {
        System.out.println(userInfoMapper.selectAll());
    }

    @Test
    void selectAllById() {
        System.out.println(userInfoMapper.selectAllById(4));
    }

    @Test
    void selectAllById2() {
        System.out.println(userInfoMapper.selectAllById2(4));

    }

    @Test
    void selectByNameAndPassword() {
        System.out.println(userInfoMapper.selectByNameAndPassword("zhangsan", "zhangsan"));
    }

    @Test
    void insertUser() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username6");
        userInfo.setPassword("password6");
        userInfo.setAge(20);
        Integer result = userInfoMapper.insertUser(userInfo);
        System.out.println("影响行数:"+ result+"id"+ userInfo.getId());
    }
}