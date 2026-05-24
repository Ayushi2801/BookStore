package com.example.bookstore_1.Domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;

@Entity
@Table(name = "products")
public class ProductEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(nullable = false, unique = true)
    @NotEmpty(message="This can't be empty")
    private int code;

    @Column(nullable = false)
    @NotEmpty(message="This can't be empty")
    private String name;

    private String Description;
    private String Image;
}
