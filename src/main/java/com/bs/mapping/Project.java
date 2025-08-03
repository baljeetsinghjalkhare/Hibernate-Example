package com.bs.mapping;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Project {

public Project(String pcode) {
		super();
		Pcode = pcode;
	}

@Id
private String Pcode;
private String Pname;
private String Pclient;

@ManyToMany
private List<Emp> emps;// project-emp


}
