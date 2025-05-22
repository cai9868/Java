package com.example.spingblogdemo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.spingblogdemo.common.constant.constants;
import com.example.spingblogdemo.common.exception.BlogException;
import com.example.spingblogdemo.common.util.BeanTransUtils;
import com.example.spingblogdemo.mapper.BlogInfoMapper;
import com.example.spingblogdemo.pojo.dataobject.BlogInfo;
import com.example.spingblogdemo.pojo.request.AddBlogRequest;
import com.example.spingblogdemo.pojo.request.UpdateBlogRequest;
import com.example.spingblogdemo.pojo.response.BlogInfoResponse;
import com.example.spingblogdemo.service.BlogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;
@Slf4j
@Service
public class BlogServiceImpl implements BlogService {

    @Autowired
    private BlogInfoMapper blogInfoMapper;
    @Override
    public List<BlogInfoResponse> getList() {
        QueryWrapper<BlogInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BlogInfo::getDeleteFlag,constants.BLOG_NORMAL);
        List<BlogInfo> blogInfos = blogInfoMapper.selectList(queryWrapper);

         List<BlogInfoResponse> blogInfoResponses = blogInfos.stream()
                 .map(blogInfo-> BeanTransUtils.trans(blogInfo))
                 .collect(Collectors.toList());
        return blogInfoResponses;
    }

    @Override
    public BlogInfoResponse getBlogDetail(Integer blogId) {
        return BeanTransUtils.trans(getBlogInfo(blogId));
    }

    @Override
    public BlogInfo getBlogInfo(Integer blogId) {
        QueryWrapper<BlogInfo> queryWrapper = new QueryWrapper<>();
        queryWrapper.lambda().eq(BlogInfo::getDeleteFlag, constants.BLOG_NORMAL)
                .eq(BlogInfo::getId,blogId);
        return blogInfoMapper.selectOne(queryWrapper);
    }

    @Override
    public Boolean addBlog(AddBlogRequest addBlogRequest) {
        BlogInfo blogInfo = new BlogInfo();
        BeanUtils.copyProperties(addBlogRequest, blogInfo);
        try {
            Integer result = blogInfoMapper.insert(blogInfo);
            log.info("执行博客插入操作，内容：{}", blogInfo.toString());
            if(result==1){
                return true;
            }
            return false;
        }catch (Exception e){
            log.error("博客插入失败,e:{}",e.getMessage());
            throw new BlogException("内部错误，请联系管理员");
        }

    }

    @Override
    public Boolean updateBlog(UpdateBlogRequest updateBlogRequest) {
        BlogInfo blogInfo = new BlogInfo();
        BeanUtils.copyProperties(updateBlogRequest, blogInfo);
        try {
            Integer result = blogInfoMapper.updateById(blogInfo);
            log.info("执行博客更新操作，内容：{}", blogInfo.toString());
            if(result==1){
                return true;
            }
            return false;
        }catch (Exception e){
            log.error("博客更新失败,e:{}",e.getMessage());
            throw new BlogException("内部错误，请联系管理员");
        }


    }

    @Override
    public Boolean deleteBlog(Integer blogId) {
        BlogInfo blogInfo = new BlogInfo();
        blogInfo.setId(blogId);
        blogInfo.setDeleteFlag(constants.BLOG_DELETE);
        try {
            Integer result = blogInfoMapper.updateById(blogInfo);
            log.info("执行博客删除操作，内容：{}", blogInfo.toString());
            if(result==1){
                return true;
            }
            return false;
        }catch (Exception e){
            log.error("博客删除失败,e:{}",e.getMessage());
            throw new BlogException("内部错误，请联系管理员");
        }


    }
}
