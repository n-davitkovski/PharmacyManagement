package com.pharmacymanager;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "distributer_manufacturer")
public class DistributerManufacturer {
    @Id
    public int id;
    //public String name;
    @Column(name = "distributer_id")
    public int distributer_id;
    @Column(name = "manufacturer_id")
    public int manufacturer_id;
}
