package com.example.mybatisplus.mapper;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.example.mybatisplus.model.UserInfo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestExecutionListeners;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UserInfoMapperTest {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Test
    void selectByCondition() {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.select("id", "username", "age")
                .eq("age", 18)
                .like("username","lisi");
        userInfoMapper.selectList(queryWrapper).forEach(System.out::println);
    }
    @Test
    void selectByCondition2() {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().select(UserInfo::getId, UserInfo::getUsername, UserInfo::getAge)
                .eq(UserInfo::getAge, 18);
        userInfoMapper.selectList(queryWrapper).forEach(System.out::println);
    }
    @Test
    void updateByCondition() {
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("lisi");
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lt("age", 20);
        userInfoMapper.update(userInfo, queryWrapper);
    }

    @Test
    void updateByCondition2() {
        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("username","lisi1111")
                .lt("age", 20);
        userInfoMapper.update(updateWrapper);
    }
    @Test
    void updateByCondition3() {
        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        updateWrapper.set("delete_flag","1").set("age",16)
                .in("id", List.of(1,2,3));
        userInfoMapper.update(updateWrapper);

    }
    @Test
    void updateByCondition4() {
        UpdateWrapper<UserInfo> updateWrapper = new UpdateWrapper<>();
        LambdaUpdateWrapper<UserInfo> lambdaUpdateWrapper = updateWrapper.lambda();
        lambdaUpdateWrapper.set(UserInfo::getUsername,"wangwu").set(UserInfo::getAge,18)
                .eq(UserInfo::getUsername,"lisi1111");
        userInfoMapper.update(updateWrapper);

    }
    @Test
    void deleteByCondition() {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username","lisi2");
        userInfoMapper.delete(queryWrapper);
    }

   


}