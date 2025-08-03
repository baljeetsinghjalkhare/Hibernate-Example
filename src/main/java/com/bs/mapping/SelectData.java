/*package com.bs.mapping;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;

import com.bs.Utility;

public class SelectData {
public static void main(String ar[])
{
	Session ss=Utility.getSessionFactory().openSession();
	Criteria c=ss.createCriteria(Laptop.class);
	
	Criteria c1=ss.createCriteria(Emp.class);
    List<Laptop> list=c.list();
    for(Laptop e:list)
    {

        System.out.print("delete rows  ");    
    	System.out.println(e);
    	ss.delete(e);	
    }
    
    List<Emp> list1=c1.list();
    for(Emp e:list1)
    {

        System.out.print("delete rows  ");    
    	System.out.println(e);
    	ss.delete(e);	
    }
    
    List<Emp> list1=c.list();
    for(Emp e:list1)
    {
    	System.out.println(e);
    	
    	if(e==null)
    	{
    		System.out.println(e);
    		
    	}
         	
    }
    Criterion cr=Restrictions.gt("salary",50000);
	c.add(cr);
	List<Emp> emp=c.list();
	for(Emp e:emp)
	{
	System.out.println(e);
	}
    ss.close();
}
}
*/
