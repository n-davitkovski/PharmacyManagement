package com.pharmacymanager;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import java.util.ArrayList;
@Repository
public interface PharmacyRepository extends JpaRepository<Pharmacy,Integer> {
    ArrayList<Pharmacy> findAll();

    // SELEcT * From pharmacies where name = Zegin
    Pharmacy findByName(String name);
}
