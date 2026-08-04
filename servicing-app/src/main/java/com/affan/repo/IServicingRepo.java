package com.affan.repo;

import com.affan.entity.Servicing;
import com.affan.enums.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface IServicingRepo extends JpaRepository<Servicing, Long> {

    public Servicing findByCarNo(String carNo);

    public Servicing findByCustomerName(String customerName);

    public Servicing findByCustomerPhone(String customerPhone);

    public List<Servicing> findByCarName(String carName);

    public List<Servicing> findByIssueSummaryContaining(String issue);

    public List<Servicing> findByDateOfEntry(LocalDate DOE);

    public List<Servicing> findByDateOfDelivery(LocalDate DOD);

    public List<Servicing> findByPartsReplacedContaining(String part);

    public List<Servicing> findByMechanicName(String mechanicName);

    public List<Servicing> findByStatus(Status status);



}
