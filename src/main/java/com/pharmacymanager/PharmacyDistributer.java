package com.pharmacymanager;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pharmacy_distributer")
public class PharmacyDistributer {
    @Id
    public int id;
    //public String name;
    @Column(name = "pharmacy_id")
    public int pharmacy_id;
    @Column(name = "distributer_id")
    public int distributer_id;
}
