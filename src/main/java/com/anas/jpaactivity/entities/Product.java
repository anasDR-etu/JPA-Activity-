package com.anas.jpaactivity.entities;

import jakarta.persistence.*;
import lombok.*;

/**
 * @author {ANAS DR}
 **/

@Entity
@Table(name = "PRODUCTS")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @ToString

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private double price;
    private int quantity;
}
