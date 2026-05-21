package org.example.bai2;

import org.example.bai2.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Bai2Application implements CommandLineRunner {
    @Autowired
    private ProductService productService;
    public static void main(String[] args) {
        SpringApplication.run(Bai2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        productService.add();
    }
}
