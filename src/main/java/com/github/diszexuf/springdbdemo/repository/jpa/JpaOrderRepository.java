package com.github.diszexuf.springdbdemo.repository.jpa;

import com.github.diszexuf.springdbdemo.entity.Order;
import com.github.diszexuf.springdbdemo.repository.OrderRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("jpa")
public interface JpaOrderRepository extends OrderRepository, JpaRepository<Order, Long> {
}
