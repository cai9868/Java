package com.example.spingblogdemo.service;

import com.example.spingblogdemo.pojo.dataobject.BlogInfo;
import com.example.spingblogdemo.pojo.request.AddBlogRequest;
import com.example.spingblogdemo.pojo.request.UpdateBlogRequest;
import com.example.spingblogdemo.pojo.response.BlogInfoResponse;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public interface BlogService {

    List<BlogInfoResponse> getList();

    BlogInfoResponse getBlogDetail(Integer blogId);

    BlogInfo getBlogInfo(Integer blogId);

    Boolean addBlog(AddBlogRequest addBlogRequest);

    Boolean updateBlog(UpdateBlogRequest updateBlogRequest);

    Boolean deleteBlog(@NotNull(message = "id不能为null") Integer blogId);
}
