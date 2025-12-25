package com.example.entity;

import jdk.jfr.DataAmount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "PRODUCTS")
public class ProductEntity {

    @Id
    @Column(value = "ID")
    private Long id;

    @Column(value = "NAME")
    private String name;

    @Column(value = "PRICE")
    private BigDecimal price;
}
