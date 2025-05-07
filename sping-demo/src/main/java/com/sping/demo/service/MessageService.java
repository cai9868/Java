package com.sping.demo.service;

import com.sping.demo.mapper.MessageMapper;
import com.sping.demo.model.MessageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MessageService {
    @Autowired
    private MessageMapper messageMapper;

    public void insert(MessageInfo messageInfo) {
        messageMapper.insertMseeage(messageInfo);

    }
}
