package com.bs.mapping;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.bs.Utility;

public class LaptopEntry {

	public static void main(String[] args) {
		Session ss=Utility.getSessionFactory().openSession();
		Transaction tr =ss.beginTransaction();
		Laptop l1=new Laptop("l1","hp",4500);
		Laptop l2=new Laptop("l2","dell",5500);
		Laptop l3=new Laptop("l3","Mac",6500);
		
		ss.save(l1);
		ss.save(l2);
		ss.save(l3);
		
		tr.commit();
		ss.close();
				
	}

}
