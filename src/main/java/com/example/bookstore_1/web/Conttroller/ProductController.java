package com.example.bookstore_1.web.Conttroller;

import com.example.bookstore_1.Domain.ProductEntity;
import com.example.bookstore_1.Domain.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController
{
    @GetMapping(name = "get/products/page=1")
    //significance of pageNo- this line says read param page,
    //assign its value to pageNo, if it does not exists then assign default value=1 to it

    List<ProductEntity> getProducts(@RequestParam(name = "page", defaultValue = "1") int pageNo)
    {
        return ProductService.getProducts();
    }
}
