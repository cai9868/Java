package com.example.spingblogdemo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.spingblogdemo.pojo.dataobject.UserInfo;
import org.apache.ibatis.annotations.Mapper;

import javax.management.MXBean;

@Mapper
public interface UserInfoMapper extends BaseMapper<UserInfo> {
}
