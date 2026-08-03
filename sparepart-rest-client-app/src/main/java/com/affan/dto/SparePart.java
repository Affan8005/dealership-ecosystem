package com.affan.dto;

public class SparePart { // only necessary info will be provided to client

//    private Long id; // what would client do with id

    private String partName;

    private String category;

    private Double cost;

    private Boolean availability;

//    private String manufacturer; // what would client do with manufacturer

    private Integer stock;

//    private String warehouseLocation; // what would client do with warehouseLocation

    private String compatibleWith;


    public SparePart() {

    }

    public SparePart(Boolean availability, String category, String compatibleWith, Double cost, String partName, Integer stock) {
        this.availability = availability;
        this.category = category;
        this.compatibleWith = compatibleWith;
        this.cost = cost;
        this.partName = partName;
        this.stock = stock;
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

    @Override
    public String toString() {
        return "SparePart{" +
                "availability=" + availability +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", cost=" + cost +
                ", stock=" + stock +
                ", compatibleWith='" + compatibleWith + '\'' +
                '}';
    }
}
