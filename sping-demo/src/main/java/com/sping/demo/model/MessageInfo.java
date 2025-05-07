package com.sping.demo.model;

import lombok.Data;
import lombok.Locked;

import java.util.Date;

@Data
public class MessageInfo {
    private Integer id;
    public String from;
    public String to;
    public String message;
    private Integer deleteFlag;
    private Date createTime;
    private Date updateTime;
}
