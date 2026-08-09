package com.affan.entity;

import com.affan.enums.Status;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;
import java.util.List;

@Entity
public class Servicing {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String carNo;

    @NotBlank
    private String carName;

    @NotBlank
    private String customerName;

    @NotBlank
    @Column(unique = true)
    private String customerPhone;

    private LocalDate dateOfEntry;

    private LocalDate dateOfDelivery;

    @Lob
    private String issueDescription;

    @NotEmpty
    @ElementCollection
    private List<String> issueSummary;

    @ElementCollection
    private List<String> partsReplaced;

    @NotNull
    @Enumerated(EnumType.STRING)
    private Status status;

    private String remarks;

    @NotNull
    @Positive
    private Double serviceCost;

    @NotBlank
    private String mechanicName;

    private String mechanicPhone;


    public Servicing() {

    }

    public Servicing(String carName, String carNo, String customerName, String customerPhone,
                     LocalDate dateOfDelivery, LocalDate dateOfEntry, String issueDescription, List<String> issueSummary,
                     String mechanicName, String mechanicPhone, List<String> partsReplaced,
                     Double serviceCost, Status status, String remarks) {

        this.carName = carName;
        this.carNo = carNo;
        this.customerName = customerName;
        this.customerPhone = customerPhone;
        this.dateOfDelivery = dateOfDelivery;
        this.dateOfEntry = dateOfEntry;
        this.issueDescription = issueDescription;
        this.issueSummary = issueSummary;
        this.mechanicName = mechanicName;
        this.mechanicPhone = mechanicPhone;
        this.partsReplaced = partsReplaced;
        this.serviceCost = serviceCost;
        this.status = status;
        this.remarks = remarks;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCarNo() {
        return carNo;
    }

    public void setCarNo(String carNo) {
        this.carNo = carNo;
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

    public String getIssueDescription() {
        return issueDescription;
    }

    public void setIssueDescription(String issueDescription) {
        this.issueDescription = issueDescription;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMechanicName() {
        return mechanicName;
    }

    public void setMechanicName(String mechanicName) {
        this.mechanicName = mechanicName;
    }

    public String getMechanicPhone() {
        return mechanicPhone;
    }

    public void setMechanicPhone(String mechanicPhone) {
        this.mechanicPhone = mechanicPhone;
    }

    public List<String> getPartsReplaced() {
        return partsReplaced;
    }

    public void setPartsReplaced(List<String> partsReplaced) {
        this.partsReplaced = partsReplaced;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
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


    @Override
    public String toString() {
        return "Servicing{" +
                "carName='" + carName + '\'' +
                ", id=" + id +
                ", carNo='" + carNo + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerPhone='" + customerPhone + '\'' +
                ", dateOfEntry=" + dateOfEntry +
                ", dateOfDelivery=" + dateOfDelivery +
                ", issue='" + issueDescription + '\'' +
                ", partsReplaced=" + partsReplaced +
                ", status=" + status +
                ", remarks='" + remarks + '\'' +
                ", serviceCost=" + serviceCost +
                ", mechanicName='" + mechanicName + '\'' +
                ", mechanicPhone='" + mechanicPhone + '\'' +
                '}';
    }

    public List<String> getIssueSummary() {
        return issueSummary;
    }

    public void setIssueSummary(List<String> issueSummary) {
        this.issueSummary = issueSummary;
    }
}
