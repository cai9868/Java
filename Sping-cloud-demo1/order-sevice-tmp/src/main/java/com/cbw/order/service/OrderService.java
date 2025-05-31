package com.cbw.order.service;

import com.cbw.order.mapper.OrderMapper;
import com.cbw.order.model.OrderInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {
    @Autowired
    private OrderMapper orderMapper;

    public OrderInfo selectOrderById(Integer orderId) {
        return orderMapper.selsecOrderById(orderId);
    }
}
