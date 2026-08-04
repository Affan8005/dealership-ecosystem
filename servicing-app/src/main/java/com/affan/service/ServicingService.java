package com.affan.service;

import com.affan.entity.Servicing;
import com.affan.enums.Status;
import com.affan.repo.IServicingRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ServicingService implements IServicingService {

    @Autowired
    private IServicingRepo repo;

    @Override
    public Servicing addService(Servicing servicing) {

        return repo.save(servicing);

    }

    @Override
    public Servicing updateService(Servicing servicing) {
        return null;
    }

    @Override
    public String deleteService(Long id) {
        return "";
    }

    @Override
    public Servicing findById(Long id) {
        return null;
    }

    @Override
    public Servicing findByCarNo(String carNo) {
        return null;
    }

    @Override
    public Servicing findByCustomerName(String customerName) {
        return null;
    }

    @Override
    public Servicing findByCustomerPhone(String customerPhone) {
        return null;
    }

    @Override
    public List<Servicing> getAll() {
        return List.of();
    }

    @Override
    public List<Servicing> findByCarName(String carName) {
        return List.of();
    }

    @Override
    public List<Servicing> findByIssueSummaryContaining(String issue) {
        return List.of();
    }

    @Override
    public List<Servicing> findByDateOfEntry(LocalDate DOE) {
        return List.of();
    }

    @Override
    public List<Servicing> findByDateOfDelivery(LocalDate DOD) {
        return List.of();
    }

    @Override
    public List<Servicing> findByPartsReplacedContaining(String part) {
        return List.of();
    }

    @Override
    public List<Servicing> findByMechanicName(String mechanicName) {
        return List.of();
    }

    @Override
    public List<Servicing> findByStatus(Status status) {
        return List.of();
    }
}
