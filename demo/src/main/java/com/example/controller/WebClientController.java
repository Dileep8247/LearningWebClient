package com.example.controller;

import com.example.entity.ProductEntity;
import com.example.repository.ProductRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequestMapping("/products")
public class WebClientController {

    @Autowired
    ProductRepository productRepository;

    @PostMapping("/saveProduct")
    public Mono<ProductEntity> createProduct(@RequestBody ProductEntity product){


        log.info("STARTED SAVING TABLE IN TO PRODUCTS");
        return productRepository.save(product);

    }

    @GetMapping("/getProductById/{id}")
    public Mono<ProductEntity> getProduct(@PathVariable Long id){
        return productRepository.findById(id);
    }

    @GetMapping("/getAllProducts")
    public Flux<ProductEntity> getAllProducts(){
        return productRepository.findAll();
    }

}
