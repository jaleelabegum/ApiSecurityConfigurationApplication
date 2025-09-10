package com.example.ApiSecurityConfiguration.Controller;

import com.example.ApiSecurityConfiguration.Entity.Product;
import com.example.ApiSecurityConfiguration.Service.ProductService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/allProducts")
    public List<Product> fetchAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping("/allProducts/{productId}")
    public Optional<Product> fetchProductById(Integer productId){
        return productService.getProductById(productId);
    }

    @PostMapping("/saveProducts")
    public Product createProducts(Product product){
        return productService.createProduct(product);
    }

    @DeleteMapping("/deleteAllProducts")
    public void deleteAllProducts(){
        productService.deleteProduct();
    }

    @DeleteMapping("/deleteProduct/{productId}")
    public void deleteById(Integer productId){
        productService.deleteProductById(productId);
    }
}
