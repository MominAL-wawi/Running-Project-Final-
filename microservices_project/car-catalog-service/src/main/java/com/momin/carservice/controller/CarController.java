package com.momin.carservice.controller;

import com.momin.carservice.model.Car;
import com.momin.carservice.service.CarService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
 
@RestController
@RequestMapping("/cars")
public class CarController {
  private final CarService service;
  public CarController(CarService service){ this.service = service; }

  @PostMapping
  public ResponseEntity<Car> create(@RequestBody Car c){ return ResponseEntity.ok(service.create(c)); }

  @GetMapping
  public ResponseEntity<List<Car>> all(){ return ResponseEntity.ok(service.all()); }

  @GetMapping("/available")
  public ResponseEntity<List<Car>> available(){ return ResponseEntity.ok(service.available()); }

  @GetMapping("/{id}")
  public ResponseEntity<Car> get(@PathVariable Long id){ return ResponseEntity.ok(service.getById(id)); }

  @PutMapping("/{id}")
  public ResponseEntity<Car> update(@PathVariable Long id, @RequestBody Car c){ return ResponseEntity.ok(service.update(id,c)); }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}
