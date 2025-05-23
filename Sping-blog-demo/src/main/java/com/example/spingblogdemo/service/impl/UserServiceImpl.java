package com.example.spingblogdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.spingblogdemo.common.exception.BlogException;
import com.example.spingblogdemo.common.util.BeanTransUtils;
import com.example.spingblogdemo.common.util.JwtUtils;
import com.example.spingblogdemo.common.util.SecurityUtil;
import com.example.spingblogdemo.mapper.UserInfoMapper;
import com.example.spingblogdemo.pojo.dataobject.BlogInfo;
import com.example.spingblogdemo.pojo.dataobject.UserInfo;
import com.example.spingblogdemo.pojo.request.UserLoginRequest;
import com.example.spingblogdemo.pojo.response.BlogInfoResponse;
import com.example.spingblogdemo.pojo.response.UserInfoResponse;
import com.example.spingblogdemo.pojo.response.UserLoginResponse;
import com.example.spingblogdemo.service.BlogService;
import com.example.spingblogdemo.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserInfoMapper userInfoMapper;

    @Autowired
    private BlogService blogService;

    @Override
    public UserLoginResponse checkpassword(UserLoginRequest userLoginRequest) {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserInfo::getUserName,userLoginRequest.getUsername())
                .eq(UserInfo::getDeleteFlag,0);
        UserInfo userInfo = userInfoMapper.selectOne(queryWrapper);
        if(userInfo==null){
            throw new BlogException("用户不存在");
        }
//        if(!userLoginRequest.getPassword().equals(userInfo.getPassword())){
//            throw new BlogException("用户密码错误");
//        }
        if(!SecurityUtil.verify(userLoginRequest.getPassword(),userInfo.getPassword())){
            throw new BlogException("用户密码错误");
        }
        Map<String,Object> map = new HashMap<>();
        map.put("id",userInfo.getId());
        map.put("username",userInfo.getUserName());
        String token = JwtUtils.genToken(map);

        return new UserLoginResponse(userInfo.getId(),token);
    }

    @Override
    public UserInfoResponse getUserInfo(Integer userId) {
        QueryWrapper<UserInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(UserInfo::getId,userId)
                .eq(UserInfo::getDeleteFlag,0);
        UserInfo userInfo =  userInfoMapper.selectOne(queryWrapper);

        return BeanTransUtils.trans(userInfo);
    }

    @Override
    public UserInfoResponse getAuthorInfo(Integer blogId) {
        //根据BlogId获取博客信息（包含作者Id）
        BlogInfo blogInfo= blogService.getBlogInfo(blogId);
        if(blogInfo == null || blogInfo.getUserId()<= 0){
            throw new BlogException("博客不存在");
        }
        //根据作者Id，获取作者信息
        return getUserInfo(blogInfo.getUserId());
    }
}
