package com.bs;

 import org.hibernate.Session;

public class QBIExam {

	public static void main(String[] args) 
	{
	Session ss=Utility.getSessionFactory().openSession();
	Employee e = ss.get(Employee.class, 113);
	//Employee e1 = ss.load(Employee.class, 112);
	if (e!=null)
	{
	System.out.println(e);
	//System.out.println(e1);
	}
	else
	{
		System.out.println(" null data here");	
	}
	
	ss.close();
	
	//Session ss=Utility.getSessionFactory().openSession();
	
	}

}
