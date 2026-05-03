package com.anas.jpaactivity.web;

import com.anas.jpaactivity.entities.Product;
import com.anas.jpaactivity.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
@RestController
public class ProductRestController {
    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public List<Product> ListAllProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/products/{id}")
    public Product findProductById(@PathVariable Long id) {
        return productRepository.findById(id).get();
    }

    @GetMapping("/products/search")
    public List<Product> search(@RequestParam String key) {
        return productRepository.findAllByNameContains(key);
    }

    @PostMapping("/products")
    public Product save(@RequestBody Product newProduct) {
        return productRepository.save(newProduct);
    }

    @PutMapping("/products/{id}")
    public Product updateProduct(@RequestBody Product newProduct, @PathVariable Long id) {
        return productRepository.findById(id)
                .map(product -> {
                    product.setName(newProduct.getName());
                    product.setPrice(newProduct.getPrice());
                    product.setQuantity(newProduct.getQuantity());
                    return productRepository.save(product);
                })
                .orElseGet(
                        ()-> {
                            return productRepository.save(newProduct);
                        }
                );
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}
