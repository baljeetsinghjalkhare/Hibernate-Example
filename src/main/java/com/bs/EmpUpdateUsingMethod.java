package com.bs;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmpUpdateUsingMethod {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Session ss=Utility.getSessionFactory().openSession();
		
		Employee emp=ss.get(Employee.class,116);
		
		System.out.println(emp);
	
		emp.setDesg("manager");
		emp.setSal(950000);
		
		System.out.println(emp);
		
		Transaction tb=ss.beginTransaction();
		
		ss.update(emp);
		tb.commit();
		ss.close();
		
		System.out.println(emp);

	}

}
