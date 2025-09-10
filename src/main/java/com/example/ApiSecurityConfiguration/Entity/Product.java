package com.example.ApiSecurityConfiguration.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.autoconfigure.web.WebProperties;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Product {

    private String productName;
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer productId;
    private String description;
    private Double productPrice;
}
