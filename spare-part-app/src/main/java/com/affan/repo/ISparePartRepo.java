package com.affan.repo;

import com.affan.entity.SparePart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ISparePartRepo extends JpaRepository<SparePart, Long> {

    public List<SparePart> findByCategory(String category);

    public List<SparePart> findByAvailability(Boolean availability);

    public List<SparePart> findByWarehouseLocation(String warehouseLocation);

    public List<SparePart> findByManufacturer(String manufacturer);

    public SparePart findByPartName(String partName);

    public List<SparePart> findByCompatibleWith(String compatibleWith);

}
