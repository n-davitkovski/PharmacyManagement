package com.pharmacymanager;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pharmacies")
public class Pharmacy{
	@Id
	public Integer id;
	public String name;
}
