package com.affan.service;

import com.affan.entity.SparePart;
import com.affan.exception.SparePartNotFoundException;
import com.affan.repo.ISparePartRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SparePartService implements ISparePartService {

    private static final Logger log = LoggerFactory.getLogger(SparePartService.class);

    @Autowired
    private ISparePartRepo repo;

    @Override
    public SparePart addPart(SparePart part) {

        SparePart savedPart = repo.save(part);

        log.info("New spare part added: {}", savedPart.getPartName());

        return savedPart;
    }

    @Override
    public SparePart updatePart(SparePart part) {

        SparePart part1 = repo.findById(part.getId()).orElseThrow(()-> new SparePartNotFoundException("Spare Part not found with id: "+part.getId()));

        part1.setPartName(part.getPartName());

        part1.setAvailability(part.getAvailability());

        part1.setCategory(part.getCategory());

        part1.setCost(part.getCost());

        part1.setStock(part.getStock());

        part1.setWarehouseLocation(part.getWarehouseLocation());

        part1.setCompatibleWith(part.getCompatibleWith());

        part1.setManufacturer(part.getManufacturer());

        SparePart updatedPart = repo.save(part1);

        log.info("Spare part updated with id: {}", updatedPart.getId());

        return updatedPart;
    }

    @Override
    public SparePart getPart(Long id) {
        return repo.findById(id).orElseThrow(()-> new SparePartNotFoundException("Spare Part not found with Id: "+id));
    }

    @Override
    public String deletePartById(long id) {
//        Optional<SparePart> optional = repo.findById(id);
//        if (optional.isPresent()) {
//            repo.deleteById(id);
//            return "Spare Part deleted with id: "+id;
//        }
//        throw new SparePartNotFoundException("Spare Part not found with id: "+id);

        repo.findById(id)
                .orElseThrow(() ->
                        new SparePartNotFoundException("Spare Part not found with id: " + id));

        repo.deleteById(id);

        log.info("Spare part deleted with id: {}", id);

        return "Spare Part deleted with id: " + id;
    }

    @Override
    public SparePart findByPartName(String partName) {
        SparePart part = repo.findByPartName(partName);
        if (part == null) {
            throw new SparePartNotFoundException("Spare Part not found with Name: " + partName);
        }
        return part;
    }

    @Override
    public List<SparePart> searchAllParts() {
        return repo.findAll();
    }

    @Override
    public List<SparePart> findByCategory(String category) {
        List<SparePart> parts = repo.findByCategory(category);
        if (parts.isEmpty()) {
            throw new SparePartNotFoundException("No spare parts found for category: " + category);
        }
        return parts;
    }

    @Override
    public List<SparePart> findByAvailability(Boolean availability) {
        List<SparePart> parts = repo.findByAvailability(availability);
        if (parts.isEmpty()) {
            throw new SparePartNotFoundException("No spare parts found with availability: "+availability);
        }
        return parts;
    }

    @Override
    public List<SparePart> findByWarehouseLocation(String warehouseLocation) {
        List<SparePart> parts = repo.findByWarehouseLocation(warehouseLocation);
        if (parts.isEmpty()) {
            throw new SparePartNotFoundException("No spare parts found in WareHouse Located in "+warehouseLocation);
        }
        return parts;
    }

    @Override
    public List<SparePart> findByManufacturer(String manufacturer) {

        List<SparePart> parts = repo.findByManufacturer(manufacturer);
        if (parts.isEmpty()) {
            throw new SparePartNotFoundException("No spare parts found with Manufacturer: "+manufacturer);
        }
        return parts;
    }
    @Override
    public List<SparePart> findByCompatibleWith(String compatibleWith) {

        List<SparePart> parts = repo.findByCompatibleWith(compatibleWith);
        if (parts.isEmpty()) {
            throw new SparePartNotFoundException("No spare parts found for compatibility: " + compatibleWith);
        }
        return parts;
    }

}

