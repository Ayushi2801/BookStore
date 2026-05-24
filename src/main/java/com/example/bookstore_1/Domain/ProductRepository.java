package com.example.bookstore_1.Domain;

import org.springframework.data.jpa.repository.JpaRepository;

//repository for ProductEntity whose primary key type is Long
interface ProductRepository extends JpaRepository<ProductEntity,int>
{
}
