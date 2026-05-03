package com.anas.jpaactivity.repository;

import com.anas.jpaactivity.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author {ANAS DR}
 **/
public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findAllByNameContains(String key);
}
