package com.example.bookstore_1.Domain;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class ProductService
{
    private  final ProductRepository productRepository;
    //repository should not change after object creation
    //final makes dependency immutable and guarantees initialization.
    //Constructor injection ensures required dependencies are available at object creation time.
    //It improves safety, readability, and testability.

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
}
