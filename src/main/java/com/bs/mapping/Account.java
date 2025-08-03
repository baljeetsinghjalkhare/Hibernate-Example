package com.bs.mapping;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Account {

	@Id
	private String eno;
	private String bank;
	private String branch;
	
	@ManyToOne   // create only single column dose'nt create extra column
	Emp emp;
	public Account(String eno) {
		super();
		this.eno = eno;
	}
		
	
}
