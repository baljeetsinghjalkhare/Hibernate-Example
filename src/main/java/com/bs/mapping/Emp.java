package com.bs.mapping;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Emp {
   

	@Id
	private int eno;
	private String name;
	private int salary;
	
	@OneToOne(cascade=CascadeType.ALL,fetch= FetchType.LAZY)
	private Laptop laptop;
	
	@OneToMany(mappedBy="emp") //don't create extra column
	private List<Account> accounts;
	
	
	@ManyToMany(mappedBy="emps")//emp-project mapping
	private List<Project> projects;
	
	public Emp(int eno)
	{
		super();
		this.eno=eno;
	}
	
	public Emp(int eno,String name, int salary, Laptop laptop)
	{
	this.eno= eno;
	this.name=name;
	this.salary=salary;
	this.laptop=laptop;
	}
}
