package com.pharmacymanager;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "distributer")
public class Distributer {
    @Id
    public int id;
    public String name;
}
