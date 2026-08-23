package com.affan.dto.webapi;

import com.affan.enums.Status;

import java.time.LocalDate;

public class ServicingDto {

    private String carNo;

    private String carName;

    private String customerName;

    private String customerPhone;

    private LocalDate dateOfEntry;

    private LocalDate dateOfDelivery;

    private Double serviceCost;

    private Status status;

    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerPhone() {
        return customerPhone;
    }

    public void setCustomerPhone(String customerPhone) {
        this.customerPhone = customerPhone;
    }

    public LocalDate getDateOfDelivery() {
        return dateOfDelivery;
    }

    public void setDateOfDelivery(LocalDate dateOfDelivery) {
        this.dateOfDelivery = dateOfDelivery;
    }

    public LocalDate getDateOfEntry() {
        return dateOfEntry;
    }

    public void setDateOfEntry(LocalDate dateOfEntry) {
        this.dateOfEntry = dateOfEntry;
    }

    public Double getServiceCost() {
        return serviceCost;
    }

    public void setServiceCost(Double serviceCost) {
        this.serviceCost = serviceCost;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public ServicingDto() {
    }

    public ServicingDto(String carName, String carNo, String customerName, String customerPhone,
                        LocalDate dateOfDelivery, LocalDate dateOfEntry, Status status, Double serviceCost) {
        this.carName = carName;
        this.carNo = carNo;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.dateOfDelivery = dateOfDelivery;
        this.dateOfEntry = dateOfEntry;
        this.status = status;
        this.serviceCost = serviceCost;
    }
}
