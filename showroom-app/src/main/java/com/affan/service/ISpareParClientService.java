package com.affan.service;

import com.affan.dto.webapi.SparePartDto;

import java.util.List;

public interface ISpareParClientService {

    public SparePartDto getPartByName(String name);

    public List<SparePartDto> getAllParts();

    public List<SparePartDto> getAvailable(Boolean availability);

    public List<SparePartDto> getByCategory(String category);

    public List<SparePartDto> getByCompatible(String compatibleWith);

}
