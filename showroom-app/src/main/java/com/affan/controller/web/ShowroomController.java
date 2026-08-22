package com.affan.controller.web;

import com.affan.entity.Car;
import com.affan.enums.Category;
import com.affan.enums.FuelType;
import com.affan.service.IShowroomService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class ShowroomController {

    @Autowired
    private IShowroomService service;

    @PostMapping
    public ResponseEntity<Car> addCar(@RequestBody @Valid Car car) {

        return new ResponseEntity<>(service.addCar(car), HttpStatus.CREATED);

    }

    @GetMapping
    public ResponseEntity<List<Car>> getAll() {

        return new ResponseEntity<>(service.getAll(), HttpStatus.OK);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteCar(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.deleteCar(id), HttpStatus.OK);

    }

    @PutMapping
    public ResponseEntity<Car> updateCar(@RequestBody @Valid Car car) {

        return new ResponseEntity<>(service.updateCar(car), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Car> getById(@PathVariable("id") Long id) {

        return new ResponseEntity<>(service.getById(id), HttpStatus.OK);

    }

    @GetMapping("/name/{name}")
    public ResponseEntity<Car> getByName(@PathVariable("name") String carName ) {

        return new ResponseEntity<>(service.findByCarName(carName), HttpStatus.OK);

    }

    @GetMapping("/company/{company}")
    public ResponseEntity<List<Car>> getByCompany(@PathVariable("company") String company) {

        return new ResponseEntity<>(service.findByCompany(company), HttpStatus.OK);

    }

    @GetMapping("/instock/{instock}")
    public ResponseEntity<List<Car>> getByInStock(@PathVariable("instock") Boolean inStock) {

        return new ResponseEntity<>(service.findByInStock(inStock), HttpStatus.OK);

    }

    @GetMapping("/location/{loc}")
    public ResponseEntity<List<Car>> getByWarehouse(@PathVariable("loc") String warehouseLoc) {

        return new ResponseEntity<>(service.findByCarWarehouseLocation(warehouseLoc), HttpStatus.OK);

    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<Car>> getByCategory(@PathVariable("category") Category category) {

        return new ResponseEntity<>(service.findByCategory(category), HttpStatus.OK);

    }

    @GetMapping("/category/{category}/hassunroof/{hassunroof}")
    public ResponseEntity<List<Car>> getByCatAndSunroof
            (@PathVariable("category") Category category, @PathVariable("hassunroof") Boolean hasSunroof) {

        return new ResponseEntity<>(service.findByCategoryAndHasSunroof(category, hasSunroof), HttpStatus.OK);

    }

    @GetMapping("/category/{category}/fueltype/{fueltype}")
    public ResponseEntity<List<Car>> getByCatAndFuelType
            (@PathVariable("category") Category category, @PathVariable("fueltype")FuelType fuelType) {

        return new ResponseEntity<>(service.findByCategoryAndFuelType(category, fuelType), HttpStatus.OK);

    }

    @GetMapping("/totalsold/lessthan/{totalsold}")
    public ResponseEntity<List<Car>> getByTotalSoldLessThan(@PathVariable("totalsold") Long totalSold) {

        return new ResponseEntity<>(service.findByTotalSoldLessThan(totalSold), HttpStatus.OK);

    }

    @GetMapping("/price/lessthan/{price}")
    public ResponseEntity<List<Car>> getByPriceLessThan(@PathVariable("price") Double priceLess) {

        return new ResponseEntity<>(service.findByPriceLessThan(priceLess), HttpStatus.OK);

    }

    @GetMapping("/price/range/{minprice}/{maxprice}")
    public ResponseEntity<List<Car>> getByPriceBetween
            (@PathVariable("minprice") Double minPrice, @PathVariable("maxprice") Double maxPrice) {

        return new ResponseEntity<>(service.findByPriceBetween(minPrice, maxPrice), HttpStatus.OK);

    }

    @GetMapping("/sunroof/{hassunroof}")
    public ResponseEntity<List<Car>> getBySunroof(@PathVariable("hassunroof") Boolean hasSunroof) {

        return new ResponseEntity<>(service.findByHasSunroof(hasSunroof), HttpStatus.OK);

    }

    @GetMapping("/price/{price}/sunroof/{hassunroof}")
    public ResponseEntity<List<Car>> getByPriceAndSunroof(@PathVariable("price") Double price, @PathVariable("hassunroof") Boolean hasSunroof) {

        return new ResponseEntity<>(service.findByPriceLessThanAndHasSunroof(price, hasSunroof), HttpStatus.OK);

    }

    @GetMapping("/fueltype/{fueltype}/instock/{instock}")
    public ResponseEntity<List<Car>> getByFuelTypeAndInStock
            (@PathVariable("fueltype") FuelType fuelType, @PathVariable("instock") Boolean instock) {

        return new ResponseEntity<>(service.findByFuelTypeAndInStock(fuelType, instock), HttpStatus.OK);

    }

    @GetMapping("/fueltype/{fueltype}")
    public ResponseEntity<List<Car>> getByFuelType(@PathVariable("fueltype") FuelType fuelType) {

        return new ResponseEntity<>(service.findByFuelType(fuelType), HttpStatus.OK);

    }

}
