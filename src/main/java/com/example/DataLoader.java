package com.example;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product("Apple iPhone 13", "Electronics", 699.99));
            repo.save(new Product("Samsung Galaxy S21", "Electronics", 599.99));
            repo.save(new Product("Sony WH-1000XM4", "Electronics", 349.99));
            repo.save(new Product("Levi's Jeans", "Clothing", 79.99));
            repo.save(new Product("Nike Air Max", "Clothing", 129.99));
            repo.save(new Product("KitchenAid Mixer", "Home", 399.99));
            repo.save(new Product("Instant Pot", "Home", 89.99));
            repo.save(new Product("The Pragmatic Programmer", "Books", 39.99));
            repo.save(new Product("Clean Code", "Books", 29.99));
        };
    }
}
