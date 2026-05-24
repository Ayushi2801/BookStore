package com.example.bookstore_1.Domain;

import org.springframework.data.jpa.repository.JpaRepository;

interface ProductRepository extends JpaRepository<ProductEntity,Long>
{
}
