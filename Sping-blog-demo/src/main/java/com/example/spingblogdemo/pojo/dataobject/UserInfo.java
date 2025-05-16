package com.example.spingblogdemo.pojo.dataobject;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;

import java.time.LocalDate;
@Data
public class UserInfo {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String username;
    private String password;
    private String githuburl;
    private Integer deleteFlag;
    private LocalDate createTime;
    private LocalDate updateTime;
}
