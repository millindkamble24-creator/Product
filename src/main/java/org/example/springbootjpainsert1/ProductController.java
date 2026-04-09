package org.example.springbootjpainsert1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@CrossOrigin(origins = "*")//allow React
public class ProductController{


    private final ProductService service;

    public ProductController(ProductService service){
        this.service=service;
    }
    @GetMapping("/")
    public String homepage(){
        return "hey im working im home page";
    }
    @PostMapping
    public Product createProduct(@RequestBody Product product){
        return service.saveProduct(product);
    }
}
