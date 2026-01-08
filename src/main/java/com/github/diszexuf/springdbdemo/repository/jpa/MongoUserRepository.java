package com.github.diszexuf.springdbdemo.repository.jpa;

import com.github.diszexuf.springdbdemo.entity.MongoUser;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MongoUserRepository extends MongoRepository<MongoUser, String> {
}
