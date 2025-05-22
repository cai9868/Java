package com.example.spingblogdemo.service;

import com.example.spingblogdemo.pojo.dataobject.BlogInfo;
import com.example.spingblogdemo.pojo.request.AddBlogRequest;
import com.example.spingblogdemo.pojo.response.BlogInfoResponse;

import java.util.List;

public interface BlogService {

    List<BlogInfoResponse> getList();

    BlogInfoResponse getBlogDetail(Integer blogId);

    BlogInfo getBlogInfo(Integer blogId);

    Boolean addBlog(AddBlogRequest addBlogRequest);
}
