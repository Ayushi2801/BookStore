package com.example.bookstore_1.Domain;

import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
@Transactional
public class ProductService
{
    private  final ProductRepository productRepository;
    //repository should not change after object creation
    //final makes dependency immutable and guarantees initialization.
    //Constructor injection ensures required dependencies are available at object creation time.
    //It improves safety, readability, and testability.

    public ProductService(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    public List<ProductEntity> getProducts(int pageNo)
    {
        Sort sortPages = Sort.by("name").ascending();
        Pageable pageable = PageRequest.of(pageNo,10,sortPages);
        var productPage = productRepository.findAll(pageable);
        return null;
    }
}
