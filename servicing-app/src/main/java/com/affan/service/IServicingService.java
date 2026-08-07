package com.affan.service;

import com.affan.entity.Servicing;
import com.affan.enums.Status;

import java.time.LocalDate;
import java.util.List;

public interface IServicingService {

    public Servicing addService(Servicing servicing);

    public Servicing updateService(Servicing servicing);

    public Servicing updateCarNoAndCustomerName(Long id, String carNo, String CustomerName);

    public String deleteService(Long id);

    public Servicing findById(Long id);

    public Servicing findByCarNo(String carNo);

    public Servicing findByCustomerName(String customerName);

    public Servicing findByCustomerPhone(String customerPhone);

    public List<Servicing> getAll();

    public List<Servicing> findByCarName(String carName);

    public List<Servicing> findByIssueSummaryContaining(String issue);

    public List<Servicing> findByDateOfEntry(LocalDate DOE);

    public List<Servicing> findByDateOfDelivery(LocalDate DOD);

    public List<Servicing> findByPartsReplacedContaining(String part);

    public List<Servicing> findByMechanicName(String mechanicName);

    public List<Servicing> findByStatus(Status status);

}
