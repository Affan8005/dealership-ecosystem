package com.affan.service;


import com.affan.entity.SparePart;

import java.util.List;

public interface ISparePartService {

    public SparePart addPart(SparePart part);

    public SparePart updatePart(SparePart part);

    public SparePart getPart(Long id);

    public String deletePartById(long id);

    public SparePart findByPartName(String partName);

    public List<SparePart> searchAllParts();

    public List<SparePart> findByCategory(String category);

    public List<SparePart> findByAvailability(Boolean availability);

    public List<SparePart> findByWarehouseLocation(String warehouseLocation);

    public List<SparePart> findByManufacturer(String manufacturer);

    public List<SparePart> findByCompatibleWith(String compatibleWith);

}
