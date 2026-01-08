package com.github.diszexuf.springdbdemo.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.HashSet;
import java.util.Set;

@Document(collection = "users")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MongoUser {

    @Id
    private String id;

    private Integer age;

    private String name;

    @Field("roles")
    private Set<MongoRole> roles = new HashSet<>();

    public void addRole(String name) {
        roles.add(new MongoRole(name));
    }
}
