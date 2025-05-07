package com.sping.demo.Controller;

import com.sping.demo.model.MessageInfo;
import com.sping.demo.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RequestMapping("/Message")
@RestController
public class MessageController {
    @Autowired
    private MessageService messageService;
    private List<MessageInfo> messageInfoList = new ArrayList<>();
    @PostMapping("/publish")
    public String publish(@RequestBody MessageInfo messageInfo){
        if(!StringUtils.hasLength(messageInfo.getFrom())||!StringUtils.hasLength(messageInfo.getTo())||
        !StringUtils.hasLength(messageInfo.getMessage())){
            return "{\"ok\": 0}";
        }
        messageService.insert(messageInfo);

//        messageInfoList.add(messageInfo);
        return  "{\"ok\": 1}";
    }
    @GetMapping("/getList")
    public List<MessageInfo> getList(){
        return messageInfoList;
    }
}
