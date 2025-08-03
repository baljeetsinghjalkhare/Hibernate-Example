package com.bs;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;

public class QBCriteriaExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Session sn=Utility.getSessionFactory().openSession();
		
		Criteria c=sn.createCriteria(Employee.class);
	    List<Employee> emp=c.list();
	    for(Employee e:emp)
	    {
	    	System.out.println(e);
	    }

	}

}
