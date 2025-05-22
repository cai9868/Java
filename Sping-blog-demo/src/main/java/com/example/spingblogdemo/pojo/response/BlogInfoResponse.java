package com.example.spingblogdemo.pojo.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BlogInfoResponse {
    private Integer id;
    private String title;
    private String content;
    private Integer userId;
     @JsonFormat(pattern="yyyy-MM-dd")
    private LocalDateTime createTime;

//    public String getContent() {
//        return content==null?"":content.substring(0,100);
//    }
}
