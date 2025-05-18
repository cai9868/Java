package com.example.spingblogdemo.common.util;

import com.example.spingblogdemo.pojo.dataobject.BlogInfo;
import com.example.spingblogdemo.pojo.response.BlogInfoResponse;
import org.springframework.beans.BeanUtils;

public class BeanParseUtils {
    public static BlogInfoResponse trans(BlogInfo blogInfo) {

        BlogInfoResponse blogInfoResponse = new BlogInfoResponse();
        BeanUtils.copyProperties(blogInfo,blogInfoResponse);
        return blogInfoResponse;
    }
}
