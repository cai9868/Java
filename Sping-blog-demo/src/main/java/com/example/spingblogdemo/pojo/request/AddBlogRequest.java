package com.example.spingblogdemo.pojo.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;


@Data
public class AddBlogRequest {
   @NotNull(message = "userId不能为null")
    private Integer userId;
   @NotBlank(message = "标题不能为null" )
    private String title;
    @NotBlank(message = "内容不能为null" )
    private String content;
}



