package com.affan.entity;

import com.affan.enums.Category;
import com.affan.enums.DriveType;
import com.affan.enums.FuelType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    private String carName;

    @NotBlank
    private String company;

    @NotNull
    @Enumerated(EnumType.STRING)
    private DriveType driveType;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Category category;

    @NotNull
    @Enumerated(EnumType.STRING)
    private FuelType fuelType;

    @NotNull
    private Boolean inStock;

    private String carWarehouseLocation;

    @NotNull
    @PositiveOrZero
    private Long totalSold;

    @NotNull
    @Positive
    private Double price;

    private String insuranceProvider;

    @NotNull
    private Boolean hasSunroof;



    public Car(String carName, String carWarehouseLocation, Category category, String company,
               FuelType fuelType, DriveType driveType, Boolean inStock, String insuranceProvider,
               Double price, Boolean hasSunroof, Long totalSold) {
        this.carName = carName;
        this.carWarehouseLocation = carWarehouseLocation;
        this.category = category;
        this.company = company;
        this.fuelType = fuelType;
        this.driveType = driveType;
        this.inStock = inStock;
        this.insuranceProvider = insuranceProvider;
        this.price = price;
        this.hasSunroof = hasSunroof;
        this.totalSold = totalSold;
    }

    public Car() {

    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCarWarehouseLocation() {
        return carWarehouseLocation;
    }

    public void setCarWarehouseLocation(String carWarehouseLocation) {
        this.carWarehouseLocation = carWarehouseLocation;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public DriveType getDriveType() {
        return driveType;
    }

    public void setDriveType(DriveType driveType) {
        this.driveType = driveType;
    }

    public FuelType getFuelType() {
        return fuelType;
    }

    public void setFuelType(FuelType fuelType) {
        this.fuelType = fuelType;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Boolean getInStock() {
        return inStock;
    }

    public void setInStock(Boolean inStock) {
        this.inStock = inStock;
    }

    public String getInsuranceProvider() {
        return insuranceProvider;
    }

    public void setInsuranceProvider(String insuranceProvider) {
        this.insuranceProvider = insuranceProvider;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Boolean getHasSunroof() {
        return hasSunroof;
    }

    public void setHasSunroof(Boolean hasSunroof) {
        this.hasSunroof = hasSunroof;
    }

    public Long getTotalSold() {
        return totalSold;
    }

    public void setTotalSold(Long totalSold) {
        this.totalSold = totalSold;
    }
}
