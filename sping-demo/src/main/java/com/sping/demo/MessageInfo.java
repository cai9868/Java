package com.sping.demo;

import lombok.Data;
import lombok.Locked;

@Data
public class MessageInfo {
    public String from;
    public String to;
    public String message;
}
