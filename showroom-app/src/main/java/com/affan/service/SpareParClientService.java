package com.affan.service;

import com.affan.dto.webapi.SparePartDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@Service
public class SpareParClientService implements ISpareParClientService {

    @Autowired
    @Qualifier("partClient")
    private WebClient webClient;

    @Override
    public SparePartDto getPartByName(String name) {

        return webClient.get()

                .uri("/name/{name}",name)

                .retrieve()

                .bodyToMono(SparePartDto.class)

                .block();
    }

    @Override
    public List<SparePartDto> getAllParts() {
        return webClient.get()

                .uri("")

                .retrieve()

                .bodyToFlux(SparePartDto.class)

                .collectList()

                .block();
    }

    @Override
    public List<SparePartDto> getAvailable(Boolean availability) {

        return webClient.get()

                .uri("/availability/{availability}",availability)

                .retrieve()

                .bodyToFlux(SparePartDto.class)

                .collectList()

                .block();
    }

    @Override
    public List<SparePartDto> getByCategory(String category) {

        return webClient.get()

                .uri("/category/{category}",category)

                .retrieve()

                .bodyToFlux(SparePartDto.class)

                .collectList()

                .block();
    }

    @Override
    public List<SparePartDto> getByCompatible(String compatibleWith) {

        return webClient.get()

                .uri("/compatibile-with/{compatibleWith}",compatibleWith)

                .retrieve()

                .bodyToFlux(SparePartDto.class)

                .collectList()

                .block();
    }
}
