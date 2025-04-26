package com.sping.demo;

import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.security.PublicKey;
import java.util.ArrayList;
import java.util.List;

@RequestMapping("/Message")
@RestController
public class MessageController {
    private List<MessageInfo> messageInfoList = new ArrayList<>();
    @PostMapping("/publish")
    public String publish(@RequestBody MessageInfo messageInfo){
        if(!StringUtils.hasLength(messageInfo.getFrom())||!StringUtils.hasLength(messageInfo.getTo())||
        !StringUtils.hasLength(messageInfo.getMessage())){
            return "{\"ok\": 0}";
        }
        messageInfoList.add(messageInfo);
        return  "{\"ok\": 1}";
    }
    @GetMapping("/getList")
    public List<MessageInfo> getList(){
        return messageInfoList;
    }
}
