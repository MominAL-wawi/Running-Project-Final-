package com.momin.carservice.service;

import com.momin.carservice.model.Car;
import com.momin.carservice.repository.CarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarService {
  private final CarRepository repo;
  public CarService(CarRepository repo){ this.repo = repo; }

  public Car create(Car c){ return repo.save(c); }
  public Car update(Long id, Car c){ return repo.findById(id).map(existing -> {
    existing.setModel(c.getModel());
    existing.setBrand(c.getBrand());
    existing.setPricePerDay(c.getPricePerDay());
    existing.setAvailable(c.isAvailable());
    return repo.save(existing);
  }).orElseThrow(() -> new RuntimeException("Car not found")); }

  public List<Car> available(){ return repo.findByAvailableTrue(); }
  public List<Car> all(){ return repo.findAll(); }
  public Car getById(Long id){ return repo.findById(id).orElse(null); }
  public void delete(Long id){ repo.deleteById(id); }
}
