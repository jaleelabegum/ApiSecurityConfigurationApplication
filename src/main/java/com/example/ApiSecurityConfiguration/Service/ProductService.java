package com.example.ApiSecurityConfiguration.Service;

import com.example.ApiSecurityConfiguration.Entity.Product;
import com.example.ApiSecurityConfiguration.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public Product createProduct(Product product){
        return productRepository.save(product);
    }

    public Optional<Product> getProductById(Integer productId){
        return productRepository.findById(productId);
    }

    public void deleteProduct(){
        productRepository.deleteAll();
    }

    public void deleteProductById(Integer productId){
        productRepository.deleteById(productId);
    }

}
