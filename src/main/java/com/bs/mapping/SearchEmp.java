package com.bs.mapping;

import java.util.List;

import org.hibernate.Session;

import com.bs.Utility;

public class SearchEmp {

	public static void main(String[] args) {
Session ss=Utility.getSessionFactory().openSession();

Emp emp=ss.get(Emp.class, 101);
 System.out.println(emp.getEno());
 System.out.println(emp.getName());
 System.out.println(emp.getSalary());

 Laptop lap=emp.getLaptop();
 System.out.println(lap.getCode());
 System.out.println(lap.getBrand());
 System.out.println(lap.getPrice());
 
 
 System.out.println("Account table  hai bhai man dada bhai");
 
List<Account> list=emp.getAccounts();
for(Account ac1:list)
{
System.out.println("bank name - "+ac1.getBank());
System.out.println("emp account no- "+ ac1.getEno());
System.out.println("branch name - " + ac1.getBranch());
}

/*
Account ac=ss.get(Account.class,"a101");
System.out.println(ac);
*/

List<Project> pList=emp.getProjects();
for(Project p:pList)
{
System.out.println(p.getPcode()+", "+ p.getPname()+", "+p.getPclient()
);	
}
}


	}
