package com.example.productsearch;

import com.example.productsearch.entity.Product;
import com.example.productsearch.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProductSearchApplication {

    public static void main(String[] args) {
        SpringApplication.run(ProductSearchApplication.class, args);
    }

    @Bean
    CommandLineRunner loadData(ProductRepository repo) {
        return args -> {
            repo.save(new Product(null, "Laptop",       "Electronics", 75000.0));
            repo.save(new Product(null, "Phone",        "Electronics", 30000.0));
            repo.save(new Product(null, "Headphones",   "Electronics", 5000.0));
            repo.save(new Product(null, "Desk",         "Furniture",   12000.0));
            repo.save(new Product(null, "Chair",        "Furniture",   8000.0));
            repo.save(new Product(null, "Notebook",     "Stationery",  200.0));
            repo.save(new Product(null, "Pen",          "Stationery",  50.0));
            repo.save(new Product(null, "Monitor",      "Electronics", 20000.0));
            repo.save(new Product(null, "Bookshelf",    "Furniture",   6000.0));
            repo.save(new Product(null, "Stapler",      "Stationery",  300.0));
            System.out.println("Sample products inserted!");
        };
    }
}
