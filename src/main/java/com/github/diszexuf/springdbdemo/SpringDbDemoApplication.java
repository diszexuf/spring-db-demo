package com.github.diszexuf.springdbdemo;

import com.github.diszexuf.springdbdemo.entity.*;
import com.github.diszexuf.springdbdemo.repository.OrderRepository;
import com.github.diszexuf.springdbdemo.repository.ProductRepository;
import com.github.diszexuf.springdbdemo.repository.UserRepository;
import com.github.diszexuf.springdbdemo.repository.jpa.MongoUserRepository;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.weaver.ast.Or;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@SpringBootApplication
@Slf4j
public class SpringDbDemoApplication {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private EntityManager entityManager;

    @Autowired
    private MongoUserRepository mongoUserRepository;

    public static void main(String[] args) {
        SpringApplication.run(SpringDbDemoApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
//    @Transactional
    public void onEvent() {
        mongoExample();
//        postgresExample();
    }

    public void mongoExample() {
        var user = new MongoUser(
                UUID.randomUUID().toString(),
                42,
                "Mongo User Name",
                new HashSet<>()
        );
        log.info("Save user in repository");
        user = mongoUserRepository.save(user);
        log.info("User was saved: {}", user);
        log.info("Add role for user");
        user.addRole("ROLE_USER");
        user = mongoUserRepository.save(user);
        log.info("Updated user: {}", user);
        log.info("Find user by ID: {}", mongoUserRepository.findById(user.getId()).get());

        mongoUserRepository.save(new MongoUser(
                null,
                50,
                "New user",
                Set.of(new MongoRole("ROLE_ADMIN"))
        ));

        log.info("Find all users: {}", mongoUserRepository.findAll());
        log.info("Delete user by ID: {}", user.getId());
        mongoUserRepository.deleteById(user.getId());
        log.info("User by ID not found: {}", mongoUserRepository.findById(user.getId()).isEmpty());
    }

    public void exceptionMethod() {
        throw new RuntimeException("Some exception");
    }

    public void postgresExample() {
        User user1 = new User();
        user1.setName("John Doe");
        User user2 = new User();
        user2.setName("Jane Smith");
        user1 = userRepository.save(user1);
        user2 = userRepository.save(user2);

        log.info("------");
        log.info("User 1: {} ", userRepository.findById(user1.getId()));
        log.info("User 2: {} ", userRepository.findById(user2.getId()));
        log.info("All users: {}", userRepository.findAll());
        log.info("------");

        Product product1 = new Product();
        product1.setName("Product A");
        product1.setPrice(new BigDecimal(10.99));
        Product product2 = new Product();
        product2.setName("Product B");
        product2.setPrice(new BigDecimal(15.99));
        Product product3 = new Product();
        product3.setName("Product C");
        product3.setPrice(new BigDecimal(7.99));
        product1 = productRepository.save(product1);
        product2 = productRepository.save(product2);
        product3 = productRepository.save(product3);

        log.info("-------");
        log.info("Product 1: {} ", productRepository.findById(product1.getId()));
        log.info("Product 2: {} ", productRepository.findById(product2.getId()));
        log.info("Product 3: {} ", productRepository.findById(product3.getId()));
        log.info("First and second products: {}", productRepository.findAll(
                Pageable.ofSize(2)
        ).getContent());
        log.info("-------");

//        exceptionMethod();

        Order order1 = new Order();
        order1.setUser(user1);
        Set<Product> products1 = new HashSet<>();
        products1.add(product1);
        products1.add(product2);
        order1.setProducts(products1);
        order1.setPrice(order1.getProducts().stream().map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        Order order2 = new Order();
        order2.setUser(user2);
        Set<Product> products2 = new HashSet<>();
        products2.add(product3);
        order2.setProducts(products2);
        order2.setPrice(order2.getProducts().stream().map(Product::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add));

        orderRepository.save(order1);
        orderRepository.save(order2);

        log.info("-------");
        log.info("All users after save orders: {}", userRepository.findAll());
        log.info("-------");

        log.info("Order 1: {} ", orderRepository.findById(order1.getId()));
        log.info("Order 2: {} ", orderRepository.findById(order2.getId()));
        log.info("All orders by user 1: {}", orderRepository.findAllByUserId(user1.getId()));
        log.info("All orders: {}", orderRepository.findAll());

        log.info("Delete order by id {}", order1.getId());
        orderRepository.deleteById(order1.getId());
        log.info("All orders after delete: {}", orderRepository.findAll());
        log.info("-------");

        entityManager.detach(user2);

        log.info("-------");
        log.info("Delete user by id: {}", user2);
        userRepository.deleteById(user2.getId());
        log.info("Orders after delete user: {}", orderRepository.findAll());
        log.info("All users: {}", userRepository.findAll());
        log.info("-------");

        log.info("Test data inserted successfully!");
    }
}
