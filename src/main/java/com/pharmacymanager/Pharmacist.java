package com.pharmacymanager;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity(name = "pharmacists")
public class Pharmacist{
	@Id
	public Integer id;
	public String name;
	public int age;
	public int salary;
	@Column(name = "pharmacyId")
	public int pharmacyId;
}
