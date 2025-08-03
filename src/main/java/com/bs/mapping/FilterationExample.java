package com.bs.mapping;
import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Restrictions;

import com.bs.Utility;

public class FilterationExample 
{
public static void main(String arr[])
{
	Session ss=Utility.getSessionFactory().openSession();
	
	Criteria c=ss.createCriteria(Emp.class);
			c.createAlias("accounts","account");
			c.add(Restrictions.eqOrIsNull("account.branch", "bhopal"));
	List<Emp> list=c.list();
	
	for(Emp emps:list)
	{
		System.out.println(emps.getName()+","+emps.getSalary());
		List<Account> actlist=emps.getAccounts();
		
		for(Account a:actlist)
		{
			System.out.println(a.getEno()+","+a.getBank()+", "+a.getBranch());
		}
		System.out.println("-------------------------------------------------------");
	}
	
	System.out.println("------------------------------------------------------------------====");
	ss.close();
}

}


/*
 
	Criteria c=ss.createCriteria(Emp.class);
		
	c.createAlias("laptop","lapy");
	
	c.add(Restrictions.gt("lapy.price",60000));
	List<Emp> list=c.list();
	
	for(Emp emps:list)
	{
		System.out.println(emps.getName()+","+emps.getSalary()+" ,"+ emps.getLaptop().getPrice());
 
	}
 * */
 

/*
 * 
 * Criteria c=ss.createCriteria(Emp.class);
	Criterion cr=Restrictions.gt("salary",50000);
	c.add(cr);
	List<Emp> list=c.list();
	for(Emp emps:list)
	{
		System.out.println(emps.getName()+","+emps.getSalary()+","+emps.getLaptop().getCode()+"," +emps.getLaptop().getBrand()+","+emps.getLaptop().getPrice());

	}
 
 */



/*
 * 
 * Criteria c=ss.createCriteria(Emp.class);
	c.createAlias("laptop","lapy");
	c.add(Restrictions.lt("lapy.price",60000));
			
	List<Emp> list=c.list();
	for(Emp emps:list)
	{
		System.out.println(emps.getName()+","+emps.getSalary()+","+emps.getLaptop().getCode()+"," +emps.getLaptop().getBrand()+","+emps.getLaptop().getPrice());

	}
 * 
 * */
