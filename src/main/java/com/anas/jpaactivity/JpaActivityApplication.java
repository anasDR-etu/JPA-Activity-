package com.anas.jpaactivity;

import com.anas.jpaactivity.entities.Product;
import com.anas.jpaactivity.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;

@SpringBootApplication
public class JpaActivityApplication implements CommandLineRunner {
    @Autowired
    private ProductRepository productRepository;
    public static void main(String[] args) {

        SpringApplication.run(JpaActivityApplication.class, args);

    }

    @Override
    public void run(String... args) throws Exception {
        productRepository.save(new Product(null,"printer",1520,12));
        productRepository.save(new Product(null,"laptop HP",4500,40));
        productRepository.save(new Product(null,"smart phone samsung",3000,35));


        List<Product> products = productRepository.findAll();
        products.forEach(p -> {
            System.out.println(p.getName());
            System.out.println(p.getPrice());
            System.out.println(p.getQuantity());
        });
    }
}
