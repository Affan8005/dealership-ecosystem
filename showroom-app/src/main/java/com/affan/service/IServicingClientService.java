package com.affan.service;

import com.affan.dto.webapi.ServicingDto;
import com.affan.enums.Status;

import java.time.LocalDate;
import java.util.List;

public interface IServicingClientService {

    public ServicingDto findByCarNo(String carNo);

    public List<ServicingDto> findByCarName(String carName);

    public ServicingDto findByCustomerName(String customerName);

    public List<ServicingDto> getAll();

    public ServicingDto findByCustomerPhone(String customerPhone);

    public List<ServicingDto> findByDateOfEntry(LocalDate DOE);

    public List<ServicingDto> findByDateOfDelivery(LocalDate DOD);

    public List<ServicingDto> findByStatus(Status status);

}
