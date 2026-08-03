package com.affan.repo;

import com.affan.entity.Car;
import com.affan.enums.Category;
import com.affan.enums.FuelType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IShowroomRepo extends JpaRepository<Car, Long> {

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
