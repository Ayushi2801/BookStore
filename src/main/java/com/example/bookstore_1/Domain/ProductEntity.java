package com.example.bookstore_1.Domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Entity
@Data
@Table(name = "products")
public class ProductEntity
{
    //@NotEmpty works only on:String,Collection,Array

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    @Column(nullable = false, unique = true)
    @NotEmpty(message="This can't be empty")
    private String code;

    @Column(nullable = false)
    @NotEmpty(message="This can't be empty")
    private String name;

    private String description;
    private String image;
}
