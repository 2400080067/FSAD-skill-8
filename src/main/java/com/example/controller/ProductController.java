package com.example.controller;

import com.example.model.Product;
import com.example.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Product>> getByCategory(@PathVariable String category) {
        return ResponseEntity.ok(productRepository.findByCategory(category));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> getByPriceRange(@RequestParam double min, @RequestParam double max) {
        return ResponseEntity.ok(productRepository.findByPriceBetween(min, max));
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<Product>> getSortedByPrice() {
        return ResponseEntity.ok(productRepository.findAllOrderByPriceAsc());
    }

    @GetMapping("/expensive/{price}")
    public ResponseEntity<List<Product>> getExpensive(@PathVariable double price) {
        return ResponseEntity.ok(productRepository.findProductsWithPriceGreaterThan(price));
    }
}
