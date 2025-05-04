package com.cbw.mybatis.mapper;

import com.cbw.mybatis.model.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserInfoMapperXML {
    List<UserInfo> selectAll();
}
