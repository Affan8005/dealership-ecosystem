package com.affan.dto.webapi;

public class SparePartDto {

    private String partName;

    private String category;

    private Double cost;

    private Boolean availability;

    private Integer stock;

    private String compatibleWith;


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

    public String getCompatibleWith() {
        return compatibleWith;
    }

    public void setCompatibleWith(String compatibleWith) {
        this.compatibleWith = compatibleWith;
    }

    public SparePartDto(Boolean availability, String category, String compatibleWith, Double cost,
                        String partName, Integer stock) {
        this.availability = availability;
        this.category = category;
        this.compatibleWith = compatibleWith;
        this.cost = cost;
        this.partName = partName;
        this.stock = stock;
    }

    public SparePartDto() {

    }

    @Override
    public String toString() {
        return "SparePartDto{" +
                "availability=" + availability +
                ", partName='" + partName + '\'' +
                ", category='" + category + '\'' +
                ", cost=" + cost +
                ", stock=" + stock +
                ", compatibleWith='" + compatibleWith + '\'' +
                '}';
    }
}
