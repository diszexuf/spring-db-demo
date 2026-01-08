package com.github.diszexuf.springdbdemo.repository;

import com.github.diszexuf.springdbdemo.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface ProductRepository {
    Optional<Product> findById(Long id);

    Page<Product> findAll(Pageable pageable);

    Product save(Product product);
}
