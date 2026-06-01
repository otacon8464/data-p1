package com.codigo.service;

import com.codigo.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerService {

    Customer create(Customer customer);
    Optional<Customer> findById(Long id);
    List<Customer> findAll();
    Customer update(Long id, Customer customer);
    void delete(long id);

}
