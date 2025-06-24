package com.cbw.order.service;

import com.cbw.order.mapper.OrderMapper;
import com.cbw.order.model.OrderInfo;
import com.cbw.order.model.ProductInfo;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private RestTemplate restTemplate;

    

    public OrderInfo  selectOrderById(Integer orderId) {
        OrderInfo orderInfo = orderMapper.selsecOrderById(orderId);
        String url = "http://product-service/product/select?productId=" + orderInfo.getProductId();
        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
 