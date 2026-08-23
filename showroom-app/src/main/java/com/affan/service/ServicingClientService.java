package com.affan.service;

import com.affan.dto.webapi.ServicingDto;
import com.affan.enums.Status;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.LocalDate;
import java.util.List;

@Service
public class ServicingClientService implements IServicingClientService {

    @Autowired
    @Qualifier("serviceClient")
    private WebClient webClient;

    @Override
    public ServicingDto findByCarNo(String carNo) {

        return webClient.get()

                .uri("/car-no/{car-no}",carNo)

                .retrieve()

                .bodyToMono(ServicingDto.class)

                .block();

    }

    @Override
    public List<ServicingDto> findByCarName(String carName) {

        return webClient.get()

                .uri("/car/name/{car-name}",carName)

                .retrieve()

                .bodyToFlux(ServicingDto.class)

                .collectList()

                .block();

    }

    @Override
    public ServicingDto findByCustomerName(String customerName) {

        return webClient.get()

                .uri("/customer/name/{customer-name}",customerName)

                .retrieve()

                .bodyToMono(ServicingDto.class)

                .block();

    }

    @Override
    public List<ServicingDto> getAll() {

        return webClient.get()

                .uri("")

                .retrieve()

                .bodyToFlux(ServicingDto.class)

                .collectList()

                .block();
    }

    @Override
    public ServicingDto findByCustomerPhone(String customerPhone) {

        return webClient.get()

                .uri("/customer/phone/{customer-phone}",customerPhone)

                .retrieve()

                .bodyToMono(ServicingDto.class)

                .block();

    }

    @Override
    public List<ServicingDto> findByDateOfEntry(LocalDate DOE) {

        return webClient.get()

                .uri("/date/entry/{doe}",DOE)

                .retrieve()

                .bodyToFlux(ServicingDto.class)

                .collectList()

                .block();

    }

    @Override
    public List<ServicingDto> findByDateOfDelivery(LocalDate DOD) {

        return webClient.get()

                .uri("/date/delivery/{dod}",DOD)

                .retrieve()

                .bodyToFlux(ServicingDto.class)

                .collectList()

                .block();

    }

    @Override
    public List<ServicingDto> findByStatus(Status status) {

        return webClient.get()

                .uri("/status/{status}",status)

                .retrieve()

                .bodyToFlux(ServicingDto.class)

                .collectList()

                .block();

    }
}
