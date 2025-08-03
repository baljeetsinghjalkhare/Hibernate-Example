package com.bs.mapping;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class searchProject {
   public static void main(String ar[])
   {
	  Configuration config=new Configuration().configure();
	  SessionFactory sf=config.buildSessionFactory();
	  Session ss=sf.openSession();
	  
	  
	  Project p=ss.get(Project.class,"p1");
	  
		 System.out.println(p.getPcode()+", "+ p.getPname()+", "+p.getPclient());
		 
	 List <Emp> emps=p.getEmps();
		 for(Emp emp:emps)
		 {
	  System.out.println(emp.getEno()+", "+emp.getName()+", "+emp.getSalary());
		 }
	
	  
	  System.out.println("Project-emp Bi directional ");
	    
   }
}
