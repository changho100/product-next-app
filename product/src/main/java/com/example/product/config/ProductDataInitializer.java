package com.example.product.config;

import com.example.product.entity.Product;
import com.example.product.service.ProductService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class ProductDataInitializer {

    private final ProductService productService;

    public ProductDataInitializer(ProductService productService) {
        this.productService = productService;
    }

    @PostConstruct
    public void init() {
        productService.addProduct(new Product("노트북", "고성능 게이밍 노트북", 1500000.0));
        productService.addProduct(new Product("마우스", "무선 마우스", 25000.0));
        productService.addProduct(new Product("키보드", "기계식 키보드", 80000.0));
        productService.addProduct(new Product("모니터", "27인치 4K 모니터", 500000.0));
        productService.addProduct(new Product("헤드셋", "게이밍 헤드셋", 120000.0));
    }
}