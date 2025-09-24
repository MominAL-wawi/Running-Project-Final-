package com.momin.customerservice.service;

import com.momin.customerservice.model.Customer;
import com.momin.customerservice.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
  private final CustomerRepository repo;
  public CustomerService(CustomerRepository repo){ this.repo = repo; }

  public Customer create(Customer c){ return repo.save(c); }

  public Customer update(Long id, Customer c){
    return repo.findById(id).map(existing -> {
      existing.setName(c.getName());
      existing.setEmail(c.getEmail());
      existing.setPhone(c.getPhone());
      return repo.save(existing);
    }).orElseThrow(() -> new RuntimeException("Customer not found"));
  }

  public Customer getById(Long id){ return repo.findById(id).orElse(null); }
  public List<Customer> getAll(){ return repo.findAll(); }
  public void delete(Long id){ repo.deleteById(id); }
}
