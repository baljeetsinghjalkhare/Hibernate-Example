package com.bs.mapping;	

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.bs.Utility;

public class EmpEntry1 {
	public static void main(String ar[])
	{
		
		Session ss=Utility.getSessionFactory().openSession();
	    Transaction tr=ss.beginTransaction();
		    
	    
	    Emp e1=new Emp(101,"abc",50000,new Laptop("l1","hp",45000));
	    
	    Emp e2=new Emp(102,"bbb",60000,new Laptop("l2","dell",55000));
	    
	    Emp e3=new Emp(103,"ccc",70000,new Laptop("l3","mac",65000));
	    
	    ss.save(e1);
	    ss.save(e2);
	    ss.save(e3);
	    
	    tr.commit(); 
	    ss.close();
	    System.out.println("Data Stored ho gya bhaiii ");
	    
	}
}

