package com.pharmacymanager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pharmacy_manufacturers")
public class PharmacyManufacturer{
	@Id
	public Integer id;
	@Column(name = "pharmacyId")
	public int pharmacy_id;
	@Column(name = "manufacturerId")
	public int manufacturer_id;
}
