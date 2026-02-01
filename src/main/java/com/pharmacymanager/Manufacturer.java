package com.pharmacymanager;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "manufacturers")
public class Manufacturer{

	public Manufacturer() {}

	@Id
	public Integer id;
	public String name;
}
