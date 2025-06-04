package com.cbw.order.service;

import com.cbw.order.mapper.OrderMapper;
import com.cbw.order.model.OrderInfo;
import com.cbw.order.model.ProductInfo;
import jakarta.annotation.PostConstruct;
import lombok.val;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class OrderService {
    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private DiscoveryClient discoveryClient;
    //计数器
    private AtomicInteger count = new AtomicInteger(1);
    private List<ServiceInstance> instances;
    @PostConstruct
    public void init(){
        //1.从Eureka中获取服务列表
        instances = discoveryClient.getInstances("product-service");
    }

    public OrderInfo  selectOrderById(Integer orderId) {
        OrderInfo orderInfo = orderMapper.selsecOrderById(orderId);
        //计算轮流的实例 index
        int index = count.getAndIncrement()%instances.size();
        //获取实例
        String uri = instances.get(index).getUri().toString();
        //拼接URL
//        String url = uri + "/product/select?productId=" + orderInfo.getProductId();
        String url = "http://product-service/product/select?productId=" + orderInfo.getProductId();
        ProductInfo productInfo = restTemplate.getForObject(url, ProductInfo.class);
        orderInfo.setProductInfo(productInfo);
        return orderInfo;
    }
}
 