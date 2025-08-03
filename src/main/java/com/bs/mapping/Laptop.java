package com.bs.mapping;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToOne;

import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
public class Laptop {
@Id
private String   code;
private String brand;
private int price;
@OneToOne(mappedBy="laptop")
Emp emp;

public Laptop(String code)
{
	this.code=code;
}
public Laptop(String code, String brand, int price)
{
	super();
	this.code=code;
	this.brand=brand;
	this.price=price;
	
}
}

