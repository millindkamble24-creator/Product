package org.example.springbootjpainsert1;

import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository repo;

    public ProductService(ProductRepository repo){
        this.repo=repo;
    }

    public Product saveProduct(Product product){
        return repo.save(product);
    }
}
