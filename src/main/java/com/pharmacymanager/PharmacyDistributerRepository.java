package com.pharmacymanager;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface PharmacyDistributerRepository extends CrudRepository<PharmacyDistributer,Integer>{
    @Query(nativeQuery = true, value = "SELECT * FROM pharmacy_distributer WHERE distributer_id = :d_id")
    ArrayList<PharmacyDistributer> findPharmacyDistributerByDistributerId(@Param("d_id") Integer distributer_id);
}
