package com.ecommerce.productsearch.config;

import com.ecommerce.productsearch.entity.Product;
import com.ecommerce.productsearch.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(new Product("iPhone 15", "Electronics", 79999));
                productRepository.save(new Product("Bluetooth Speaker", "Electronics", 2999));
                productRepository.save(new Product("Running Shoes", "Fashion", 4499));
                productRepository.save(new Product("Office Chair", "Furniture", 6999));
                productRepository.save(new Product("Coffee Maker", "Home Appliances", 5499));
                productRepository.save(new Product("Gaming Mouse", "Electronics", 1999));
                productRepository.save(new Product("Backpack", "Fashion", 1599));
            }
        };
    }
}
