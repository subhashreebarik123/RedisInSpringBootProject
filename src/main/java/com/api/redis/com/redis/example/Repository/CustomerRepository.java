package com.api.redis.com.redis.example.Repository;


import com.api.redis.com.redis.example.Model.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
 public interface CustomerRepository extends CrudRepository<Customer,String> {



}