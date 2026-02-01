package com.pharmacymanager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "products")
public class Product{
	@Id
	public Integer id;
	public String name;
	public String description;
	@Column(name = "manufacturerId")
	public int manufacturer_id;
	public Integer price;
	@Column(name = "distributerId")
	public int distributer_id;
}
