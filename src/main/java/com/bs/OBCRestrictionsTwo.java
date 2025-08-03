package com.bs;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Criterion;
import org.hibernate.criterion.Restrictions;

public class OBCRestrictionsTwo
{

	public static void main(String[] args) 
	{
		// TODO Auto-generated method stub
Session sn=Utility.getSessionFactory().openSession();
Criteria c=sn.createCriteria(Employee.class);

Criterion crt4=Restrictions.in("sal",60000,80000);
//Criterion crt1=Restrictions.eq("desg", "se");
//Criterion crt2=Restrictions.ge("sal", 60000);
//Criterion crt3=Restrictions.or(crt1,crt2);
//c.add(crt1);
//c.add(crt2);
//c.add(crt3);

c.add(crt4);
List<Employee> emp=c.list();

	System.out.println(emp);

sn.close();
	}

}
