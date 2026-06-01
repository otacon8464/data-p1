package com.codigo.service.impl;

import com.codigo.entity.Customer;
import com.codigo.repository.CustomerRepository;
import com.codigo.service.CustomerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
//@RequiredArgsConstructor
@Slf4j
public class CustomerServiceImpl implements CustomerService{

    private final CustomerRepository repo;

    public CustomerServiceImpl(CustomerRepository repo) {
        this.repo = repo;
    }

    @Transactional
    @Override
    public Customer create(Customer customer) {
        log.info("Creando al cliente: {}", customer.getName());
        return repo.save(customer); //
    }

    @Override
    public Optional<Customer> findById(Long id) {
        return repo.findById(id); //
    }

    @Override
    public List<Customer> findAll() {
        return repo.findAll(); //
    }

    @Transactional
    @Override
    public Customer update(Long id, Customer customer) {
        return repo.findById(id).map(existing -> {
            existing.setName(customer.getName());
            existing.setEmail(customer.getEmail());
            existing.setAddress(customer.getAddress());
            return repo.save(existing);
        }).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    @Transactional
    @Override
    public void delete(long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id); //
        } else {
            throw new RuntimeException("No se puede eliminar, el cliente no existe");
        }
    }
}