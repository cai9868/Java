package com.example.productservice.controller;

import com.example.productservice.model.ProductInfo;
import com.example.productservice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/product")
public class ProductController {
    @Autowired
    private ProductService productService;
    @RequestMapping("/select")
    public ProductInfo selectProductById(Integer productId) {
        ProductInfo productInfo =new ProductInfo();
        productInfo.setId(productId);
        return productService.selectProductById(productId);
    }
}
