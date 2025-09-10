package com.example.ApiSecurityConfiguration.Repository;

import com.example.ApiSecurityConfiguration.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product,Integer> {
}
