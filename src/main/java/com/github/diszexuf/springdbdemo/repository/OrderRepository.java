package com.github.diszexuf.springdbdemo.repository;

import com.github.diszexuf.springdbdemo.entity.Order;

import java.util.List;
import java.util.Optional;

public interface OrderRepository {
    Optional<Order> findById(Long id);

    List<Order> findAll();

    List<Order> findAllByUserId(Long userId);

    Order save(Order order);

    void deleteById(Long id);
}
