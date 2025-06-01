package com.cbw.order.controller;

import com.cbw.order.model.OrderInfo;
import com.cbw.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@Slf4j
@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;
    @RequestMapping("/select")
    public OrderInfo selectOrderById(Integer orderId) {
        OrderInfo orderInfo = new OrderInfo();
        orderInfo.setId(orderId);
        return orderService.selectOrderById(orderId);
    }

}
