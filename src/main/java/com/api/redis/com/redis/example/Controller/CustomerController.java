package com.api.redis.com.redis.example.Controller;


import com.api.redis.com.redis.example.Model.Customer;
import com.api.redis.com.redis.example.Service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {


    @Autowired
    private CustomerService customerService;


    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer){

        return customerService.addCustomer(customer);
    }


    @GetMapping
    public List<Customer> getListOfCustomers(){

        return customerService.getAllCustomers();
    }


    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable int id){

        return customerService.getCustomerById(id);
    }


    @PutMapping("/{id}")
    public Customer
    updateCustomer(@PathVariable int id,
                   @RequestBody Customer newCustomer){

        return customerService.updateCustomerById(id, newCustomer);
    }


    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable int id){

        customerService.deleteCustomerById(id);
        return "Customer Deleted Successfully";
    }
}