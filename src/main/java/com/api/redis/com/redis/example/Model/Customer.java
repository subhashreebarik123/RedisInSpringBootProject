package com.api.redis.com.redis.example.Model;


import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.redis.core.RedisHash;
import org.springframework.data.redis.core.index.Indexed;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@RedisHash(value = "Customer")
public class Customer {

    @Id
    @Indexed
    private int id;
    private String name;
    private long phone;
    private String email;
}