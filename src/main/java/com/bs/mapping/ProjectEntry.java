package com.bs.mapping;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.bs.Utility;

public class ProjectEntry {

	public static void main(String[] args) {
		
		Session ss=Utility.getSessionFactory().openSession();
		Transaction tr=ss.beginTransaction();
		
		Emp e1=new Emp(101);
		Emp e2=new Emp(102);
		Emp e3=new Emp(103);
		
		List<Emp> list1=Arrays.asList(e1,e2);
		List<Emp> list2=Arrays.asList(e2,e3);
		List<Emp> list3=Arrays.asList(e1,e3);
		
		Project pjt1=new Project("p1","SysDEV","Indew",list1);
		
		Project pjt2=new Project("p2","BankDev","SBI",list2);
		
		Project pjt3=new Project("p3","TradeWeb","Amazone",list3);
		
		ss.save(pjt1);
		ss.save(pjt2);
		ss.save(pjt3);
		
		tr.commit();
		ss.close();	
		System.out.println("Project data Store successfully");
		
	}

}
