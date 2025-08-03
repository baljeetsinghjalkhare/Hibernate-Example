package com.bs;

import java.util.List;

import org.hibernate.SQLQuery;
import org.hibernate.Session;

public class SQlExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session ss=Utility.getSessionFactory().openSession();
		
		//String sql="Select * from employee";
		
		SQLQuery query=ss.createSQLQuery("Select * from employee");
		
		List<Employee> list = query.list();
		
		for(Employee emp:list)
		{
			System.out.println(emp);
		}
		
		
	}

}
