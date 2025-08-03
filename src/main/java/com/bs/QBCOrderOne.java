package com.bs;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.criterion.Order;

public class QBCOrderOne {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Session sn=Utility.getSessionFactory().openSession();
Criteria c=sn.createCriteria(Employee.class);

Order order1=Order.asc("name");
Order order2=Order.desc("desg");
c.addOrder(order1);

List<Employee> emp=c.list();
for(Employee e:emp)
{
	System.out.println(e);
}

sn.close();

	}


}
