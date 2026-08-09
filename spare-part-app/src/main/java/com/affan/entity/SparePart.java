package com.affan.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;

@Entity
public class SparePart {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    private String partName;

    @NotBlank
    private String category;

    @Positive
    private Double cost;

    @NotNull
    private Boolean availability;

    private String manufacturer;

    @PositiveOrZero
    private Integer stock;

    private String warehouseLocation;

    @NotBlank
    private String compatibleWith;


    public SparePart() {

    }

    public SparePart(Boolean availability, String category, String compatibleWith, Double cost,
                     String manufacturer, String partName, Integer stock, String warehouseLocation) {
        this.availability = availability;
        this.category = category;
        this.compatibleWith = compatibleWith;
        this.cost = cost;
        this.manufacturer = manufacturer;
        this.partName = partName;
        this.stock = stock;
        this.warehouseLocation = warehouseLocation;
    }

    public Boolean getAvailability() {
        return availability;
    }

    public void setAvailability(Boolean availability) {
        this.availability = availability;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Double getCost() {
        return cost;
    }

    public void setCost(Double cost) {
        this.cost = cost;
    }

    public String getCompatibleWith() {
        return compatibleWith;
    }

    public void setCompatibleWith(String compatibleWith) {
        this.compatibleWith = compatibleWith;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public String getWarehouseLocation() {
        return warehouseLocation;
    }

    public void setWarehouseLocation(String warehouseLocation) {
        this.warehouseLocation = warehouseLocation;
    }

    @Override
    public String toString() {
        return "SparePart{" +
                "availability=" + availability +
                ", Id=" + id +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", cost=" + cost +
                ", manufacturer='" + manufacturer + '\'' +
                ", stock=" + stock +
                ", warehouseLocation='" + warehouseLocation + '\'' +
                ", compatibleWith='" + compatibleWith + '\'' +
                '}';
    }
}
