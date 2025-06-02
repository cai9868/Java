package com.cbw.order.service;

import com.cbw.order.mapper.OrderMapper;
import com.cbw.order.model.OrderInfo;
import com.cbw.order.model.ProductInfo;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private DiscoveryClient discoveryClient;

    

    public OrderInfo  selectOrderById(Integer orderId) {
        OrderInfo orderInfo = orderMapper.selsecOrderById(orderId);
//        String url = "http://127.0.0.1:9090/product/select?productId=" + orderInfo.getProductId();
        //1.从Eureka中获取服务列表
        List<ServiceInstance> instances = discoveryClient.getInstances("product-service");
        String uri = instances.get(0).getUri().toString();
        String url = uri + "/product/select?productId=" + orderInfo.getProductId();
        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
 