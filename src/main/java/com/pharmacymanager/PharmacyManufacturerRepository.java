package com.pharmacymanager;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface PharmacyManufacturerRepository extends CrudRepository<PharmacyManufacturer,Integer>{
    @Query(nativeQuery = true, value = "SELECT * FROM pharmacy_manufacturers WHERE pharmacyId =:p_id")
    ArrayList<PharmacyManufacturer> findManufacturersByPharmacyId(@Param("p_id") Integer pharmacy_id);
}
