package com.affan.service;

import com.affan.entity.Car;
import com.affan.enums.Category;
import com.affan.enums.FuelType;

import java.util.List;

public interface IShowroomService {

    public Car addCar(Car car);

    public Car updateCar(Car car);

    public String deleteCar(Long id);

    public Car getById(Long id);

    public List<Car> getAll();

    public Car findByCarName(String carName);

    public List<Car> findByCompany(String company);

    public List<Car> findByInStock(Boolean inStock);

    public List<Car> findByCarWarehouseLocation(String carWarehouseLocation);

    public List<Car> findByCategory(Category category);

    public List<Car> findByCategoryAndHasSunroof(Category category, Boolean hasSunroof);

    public List<Car> findByCategoryAndFuelType(Category category, FuelType fuelType);

    public List<Car> findByTotalSoldLessThan(Long totalSold);

    public List<Car> findByPriceLessThan(Double price);

    public List<Car> findByPriceBetween(Double minPrice, Double maxPrice);

    public List<Car> findByHasSunroof(Boolean hasSunroof);

    public List<Car> findByPriceLessThanAndHasSunroof(Double price, Boolean hasSunroof);

    public List<Car> findByFuelType(FuelType fuelType);

    public List<Car> findByFuelTypeAndInStock(FuelType fuelType, Boolean inStock);

}
