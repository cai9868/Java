package com.cbw.mybatis.mapper;

import com.cbw.mybatis.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserInfoMapperXMLTest {

    @Autowired
    private UserInfoMapperXML userInfoMapperXML;
    @Test
    void selectAll() {
        System.out.println(userInfoMapperXML.selectAll());
    }

    @Test
    void insertUser() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username11");
        userInfo.setPassword("password11");
        userInfo.setAge(11);
        userInfoMapperXML.insertUser(userInfo);
        System.out.println(userInfo.getId());
    }

    @Test
    void deleteUser() {
        userInfoMapperXML.deleteUser(9);
    }

    @Test
    void updateUser() {
        UserInfo userInfo = new UserInfo();
        userInfo.setDeleteFlag(1);
        userInfo.setId(1);
        userInfoMapperXML.updateUser(userInfo);
    }

    @Test
    void insertUser2() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username6");
        userInfo.setPassword("password6");
        userInfo.setAge(6);
        userInfo.setGender(1);
        userInfo.setPhone("66666");
        userInfoMapperXML.insertUser2(userInfo);
    }

    @Test
    void selectByCondition() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("username1");
        //userInfo.setPassword("password5");
        System.out.println(userInfoMapperXML.selectByCondition(userInfo));
    }

    @Test
    void updateUserByCondition() {
        UserInfo userInfo = new UserInfo();
        userInfo.setId(9);
        userInfo.setPassword("123456");
        System.out.println(userInfoMapperXML.updateUserByCondition(userInfo));
    }

    @Test
    void deleteUserByCondition() {
        List<Integer> ids = List.of(7,8,9);
        userInfoMapperXML.deleteUserByCondition(ids);
    }
}