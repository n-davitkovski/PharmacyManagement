package com.pharmacymanager;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface PharmacyProductsRepository extends CrudRepository<PharmacyProduct,Integer>{

    @Query(value = "select * from pharmacy_products where pharmacyId = :p_id", nativeQuery = true)
    ArrayList<PharmacyProduct> findByPharmacyId(@Param("p_id") Integer pharmacyId);
}
