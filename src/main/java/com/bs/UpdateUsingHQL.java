package com.bs;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class UpdateUsingHQL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

Session ss=Utility.getSessionFactory().openSession();
		
		Employee emp=ss.get(Employee.class,116);
		
	    String hql="Update Employee set sal=sal+1000 where desg='sse' ";
		
	    Query query=ss.createQuery(hql);
	    
	    int n = query.executeUpdate();
	    
		System.out.println(n);
		
		Transaction tb=ss.beginTransaction();
		
		tb.commit();
		ss.close();
		
	}

}
