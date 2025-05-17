package com.example.spingblogdemo.pojo.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class BlogInfoResponse {
    private Integer id;
    private String title;
    private String content;
    private String userId;
    private LocalDate createTime;
}
