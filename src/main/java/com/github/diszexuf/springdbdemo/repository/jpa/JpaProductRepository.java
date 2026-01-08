package com.github.diszexuf.springdbdemo.repository.jpa;

import com.github.diszexuf.springdbdemo.entity.Product;
import com.github.diszexuf.springdbdemo.repository.ProductRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;


@Profile("jpa")
public interface JpaProductRepository extends ProductRepository, JpaRepository<Product, Long> {
}
