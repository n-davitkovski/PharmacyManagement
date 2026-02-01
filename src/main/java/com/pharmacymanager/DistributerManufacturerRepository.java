package com.pharmacymanager;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface DistributerManufacturerRepository extends CrudRepository<DistributerManufacturer,Integer>{
    @Query(nativeQuery = true, value = "SELECT * FROM distributer_manufacturer WHERE distributer_id = :d_id")
    ArrayList<DistributerManufacturer> findByDistributerId(@Param("d_id") Integer distributer_id);
}
