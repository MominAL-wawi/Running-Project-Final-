package com.momin.customerservice.controller;

import com.momin.customerservice.model.Customer;
import com.momin.customerservice.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
  private final CustomerService service;
  public CustomerController(CustomerService service){ this.service = service; }

  @PostMapping
  public ResponseEntity<Customer> create(@RequestBody Customer c){ return ResponseEntity.ok(service.create(c)); }

  @GetMapping("/{id}")
  public ResponseEntity<Customer> get(@PathVariable Long id){ return ResponseEntity.ok(service.getById(id)); }

  @GetMapping
  public ResponseEntity<List<Customer>> all(){ return ResponseEntity.ok(service.getAll()); }

  @PutMapping("/{id}")
  public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer c){ return ResponseEntity.ok(service.update(id, c)); }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
