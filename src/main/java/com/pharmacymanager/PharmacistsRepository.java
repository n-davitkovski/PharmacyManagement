package com.pharmacymanager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public interface PharmacistsRepository extends JpaRepository<Pharmacist,Integer> {
     ArrayList<Pharmacist> findPharmacistsByPharmacyId(Integer pharmacy_id);

     @Query(nativeQuery = true, value = "UPDATE pharmacists SET salary = :salary WHERE id = :id")
     void changeSalaryOfPharmacist(@Param("salary") Integer salary,@Param("id") Integer id);
}
