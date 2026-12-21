package com.affan.service;

import com.affan.entity.Car;
import com.affan.enums.Category;
import com.affan.enums.FuelType;
import com.affan.exception.CarNotFoundException;
import com.affan.repo.IShowroomRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowroomService implements IShowroomService {

    private static final Logger log = LoggerFactory.getLogger(ShowroomService.class);

    @Autowired
    private IShowroomRepo repo;

//    @Autowired // I KNOW CONSTRUCTOR INJECTION IS RECOMMENDED BUT I LOVE FIELD INJECTION
//    public ShowroomService(IShowroomRepo repo) {
//        this.repo = repo;
//    }

    @Override
    public Car addCar(Car car) {

        Car savedCar = repo.save(car);

        log.info("New Car added: {}", savedCar.getCarName());

        return savedCar;

    }

    @Override
    public Car updateCar(Car car) {
        Car car1 = repo.findById(car.getId()).orElseThrow(()-> new CarNotFoundException("Car not found by id: "+car.getId()));
        // Only these things can be changed by the authorized person
        car1.setCarName(car.getCarName());
//        car1.setCategory(car.getCategory()); // HOW THE HELL CAN YOU CHANGE A CATEGORY OR COMPANY OF A CAR THAT'S RIDICULOUS
//        car1.setCompany(car.getCompany());

        car1.setCarWarehouseLocation(car.getCarWarehouseLocation());

        car1.setFuelType(car.getFuelType()); // YES THEY MAY LAUNCH AN ELECTRIC OR DIESEL OR ANY FUEL TYPE

        car1.setDriveType(car.getDriveType()); // YEAH, IDT I NEED TO GIVE MANY REASONS

        car1.setInStock(car.getInStock());

        car1.setHasSunroof(car.getHasSunroof()); // YEAH, IDT I NEED TO GIVE MANY REASONS

        car1.setTotalSold(car.getTotalSold()); // YEAH, IDT I NEED TO GIVE MANY REASONS

        car1.setInsuranceProvider(car.getInsuranceProvider());

        car1.setPrice(car.getPrice()); // OBVIOUSLY

        repo.save(car1);

        log.info("Car was updated: {}",car1.getId());

        return car1;
    }

    @Override
    public String deleteCar(Long id) {

        repo.findById(id).orElseThrow(()-> new CarNotFoundException("Car not found by id: "+id));

        repo.deleteById(id);

        log.info("Car was Deleted: {}", id);

        return "Car deleted Successfully by id: "+id;
    }

    @Override
    public Car getById(Long id) {

        return repo.findById(id)
                .orElseThrow(()-> new CarNotFoundException("Car not found by id: "+id));
    }

    @Override
    public List<Car> getAll() {

        return repo.findAll();

    }

    @Override
    public Car findByCarName(String carName) {

        Car car = repo.findByCarName(carName);

        if (car == null) throw new CarNotFoundException("No Car found by name: "+carName);

        return car;
    }

    @Override
    public List<Car> findByCompany(String company) {

        List<Car> cars = repo.findByCompany(company);

        if (cars.isEmpty()) throw new CarNotFoundException("No Car found of company: "+company);

        return cars;
    }

    @Override
    public List<Car> findByInStock(Boolean inStock) {

        List<Car> cars = repo.findByInStock(inStock);

        if (cars.isEmpty()) throw
                new CarNotFoundException("No cars found with stock status: " + inStock);

        return cars;

    }

    @Override
    public List<Car> findByCarWarehouseLocation(String carWarehouseLocation) {

        List<Car> cars = repo.findByCarWarehouseLocation(carWarehouseLocation);

        if (cars.isEmpty()) throw new CarNotFoundException("No Car found in : "+carWarehouseLocation+" Warehouse");

        return cars;
    }

    @Override
    public List<Car> findByCategory(Category category) {

        List<Car> cars = repo.findByCategory(category);

        if (cars.isEmpty()) throw new CarNotFoundException("No "+category+" found in stock");

        return cars;
    }

    @Override
    public List<Car> findByCategoryAndHasSunroof(Category category, Boolean hasSunroof) {

        List<Car> cars = repo.findByCategoryAndHasSunroof(category, hasSunroof);

        if (cars.isEmpty()) throw new CarNotFoundException("No " + category + " cars found matching Sunroof availability: " + hasSunroof);

        return cars;
    }

    @Override
    public List<Car> findByCategoryAndFuelType(Category category, FuelType fuelType) {

        List<Car> cars = repo.findByCategoryAndFuelType(category, fuelType);

        if (cars.isEmpty()) throw new CarNotFoundException("No " + category + " cars found matching Fuel type: " + fuelType);

        return cars;
    }

    @Override
    public List<Car> findByTotalSoldLessThan(Long totalSold) {

        List<Car> cars = repo.findByTotalSoldLessThan(totalSold);

        if (cars.isEmpty()) throw
                new CarNotFoundException("No Cars found with total unit sold less than "+totalSold);

        return cars;
    }

    @Override
    public List<Car> findByPriceLessThan(Double price) {

        List<Car> cars = repo.findByPriceLessThan(price);

        if (cars.isEmpty()) throw new CarNotFoundException("No Cars found within budget "+price);

        return cars;
    }

    @Override
    public List<Car> findByPriceBetween(Double minPrice, Double maxPrice) {

        List<Car> cars = repo.findByPriceBetween(minPrice, maxPrice);

        if (cars.isEmpty()) throw new CarNotFoundException("No Cars found in the price range ₹" + minPrice + " - ₹" + maxPrice);

        return cars;
    }

    @Override
    public List<Car> findByHasSunroof(Boolean hasSunroof) {

        List<Car> cars = repo.findByHasSunroof(hasSunroof);

        if (cars.isEmpty()) throw new CarNotFoundException("No Cars found with Sunroof availability "+hasSunroof);

        return cars;
    }

    @Override
    public List<Car> findByPriceLessThanAndHasSunroof(Double price, Boolean hasSunroof) {

        List<Car> cars = repo.findByPriceLessThanAndHasSunroof(price, hasSunroof);

        if (cars.isEmpty()) throw new CarNotFoundException("No Cars found with price  "+price+" and Sunroof availability: "+hasSunroof);

        return cars;
    }

    @Override
    public List<Car> findByFuelType(FuelType fuelType) {

        List<Car> cars = repo.findByFuelType(fuelType);

        if (cars.isEmpty()) throw new CarNotFoundException("No Car found with Fuel Type "+fuelType);

        return cars;
    }

    @Override
    public List<Car> findByFuelTypeAndInStock(FuelType fuelType, Boolean inStock) {

        List<Car> cars = repo.findByFuelTypeAndInStock(fuelType, inStock);

        if (cars.isEmpty()) throw new CarNotFoundException("No Car found with Fuel Type "+fuelType+" and Stock status: "+inStock);

        return cars;
    }
}
 