package com.affan.service;

import com.affan.entity.Servicing;
import com.affan.enums.Status;
import com.affan.exception.ServiceNotFoundException;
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

        if (servicing.getStatus() == null) servicing.setStatus(Status.RECEIVED); // cause if the user doesn't provide any status the system will generate it

        if (servicing.getDateOfEntry() == null) servicing.setDateOfEntry(LocalDate.now()); // this is use ful as u wanna know when was the car added on system when user sent the date it can be tampered but when system generates It's what the date today is

        return repo.save(servicing);

    }

    @Override
    public Servicing updateService(Servicing servicing) { // this will be a put method

        Servicing service1 = repo.findById(servicing.getId())
                .orElseThrow(()-> new ServiceNotFoundException("Servicing record not found with id: "+servicing.getId()));

        service1.setDateOfDelivery(servicing.getDateOfDelivery());

        service1.setPartsReplaced(servicing.getPartsReplaced());

        service1.setStatus(servicing.getStatus());

        service1.setMechanicName(servicing.getMechanicName());

        service1.setMechanicPhone(servicing.getMechanicPhone());

        service1.setRemarks(servicing.getRemarks());

        service1.setServiceCost(servicing.getServiceCost());

        return repo.save(service1);

    }

    @Override
    public Servicing updateCarNoAndCustomerName(Long id, String carNo, String customerName) { // this will be a patch

        Servicing service1 = repo.findById(id).orElseThrow(()-> new ServiceNotFoundException("No Servicing found for updation with id: "+id));

        service1.setCarNo(carNo);

        service1.setCustomerName(customerName);

        return repo.save(service1);
    }


    @Override
    public String deleteService(Long id) {

        repo.findById(id).orElseThrow(()-> new ServiceNotFoundException("No Servicing found for deletion with id: "+id));

        repo.deleteById(id);

        return "Servicing deleted with id: "+id;
    }

    @Override
    public Servicing findById(Long id) {

        return repo.findById(id).orElseThrow(()-> new ServiceNotFoundException("No Servicing found with id: "+id));

    }

    @Override
    public Servicing findByCarNo(String carNo) {

        Servicing servicing = repo.findByCarNo(carNo);

        if (servicing == null) throw new ServiceNotFoundException("No Servicing found with Car Number: "+carNo);

        return servicing;

    }

    @Override
    public Servicing findByCustomerName(String customerName) {

        Servicing servicing = repo.findByCustomerName(customerName);

        if (servicing == null) throw new ServiceNotFoundException("No Servicing found with Customer Name: "+customerName);

        return servicing;

    }

    @Override
    public Servicing findByCustomerPhone(String customerPhone) {

        Servicing servicing = repo.findByCustomerPhone(customerPhone);

        if (servicing == null) throw new ServiceNotFoundException("No Servicing found with Customer Contact: "+customerPhone);

        return servicing;

    }

    @Override
    public List<Servicing> getAll() {

        List<Servicing> services = repo.findAll();

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing found add at least 1 service");

        return services;

    }

    @Override
    public List<Servicing> findByCarName(String carName) {

        List<Servicing> services = repo.findByCarName(carName);

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing found with Car Name: "+carName);

        return services;
    }

    @Override
    public List<Servicing> findByIssueSummaryContaining(String issue) {

        List<Servicing> services = repo.findByIssueSummaryContaining(issue);

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing found with issue containing: "+issue);

        return services;
    }

    @Override
    public List<Servicing> findByDateOfEntry(LocalDate DOE) {

        List<Servicing> services = repo.findByDateOfEntry(DOE);

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing were added on Date: "+DOE);

        return services;
    }

    @Override
    public List<Servicing> findByDateOfDelivery(LocalDate DOD) {

        List<Servicing> services = repo.findByDateOfDelivery(DOD);

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing is due delivery on Date: "+DOD);

        return services;
    }

    @Override
    public List<Servicing> findByPartsReplacedContaining(String part) {

        List<Servicing> services = repo.findByPartsReplacedContaining(part);

        if (services.isEmpty()) throw new ServiceNotFoundException("No servicing records found with replaced part: : "+part);

        return services;
    }

    @Override
    public List<Servicing> findByMechanicName(String mechanicName) {

        List<Servicing> services = repo.findByMechanicName(mechanicName);

        if (services.isEmpty()) throw new ServiceNotFoundException("Mechanic : "+mechanicName+" currently doesn't have any service allotted");

        return services;
    }

    @Override
    public List<Servicing> findByStatus(Status status) {

        List<Servicing> services = repo.findByStatus(status);

        if (services.isEmpty()) throw new ServiceNotFoundException("No Servicing found with status: "+status);

        return services;
    }
}
