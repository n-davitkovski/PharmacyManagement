package com.pharmacymanager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pharmacy_products")
public class PharmacyProduct{
	@Id
	public Integer id;
	@Column(name = "pharmacyId")
	public int pharmacy_id;
	@Column(name = "productId")
	public int product_id;
}
