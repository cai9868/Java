package com.cbw.mybatis.mapper;

import com.cbw.mybatis.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserInfoMapperXML {
    //第二个实现都是动态sql
    //查
    List<UserInfo> selectAll();
    List<UserInfo> selectByCondition(UserInfo userInfo);
//    增
    Integer insertUser(UserInfo userInfo);
    Integer insertUser2(UserInfo userInfo);

//    删
    Integer deleteUser(Integer id);
    Integer deleteUserByCondition(List<Integer> ids);
//    改
    Integer updateUser(UserInfo userInfo);
    Integer updateUserByCondition(UserInfo userInfo);

}
