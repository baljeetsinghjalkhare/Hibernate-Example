package com.bs.mapping;

import org.hibernate.Session;

import com.bs.Utility;

public class AccountSearch {

	public static void main(String[] args) {
	Session ss=Utility.getSessionFactory().openSession();
  
    Account acc=ss.get(Account.class,"a101");
    System.out.println(acc.getEno());
    System.out.println(acc.getBank());
    System.out.println(acc.getBranch());
     
    Emp emp=acc.getEmp();
    
    System.out.println(emp.getEno());
    System.out.println(emp.getName());
    System.out.println(emp.getSalary());
   
    ss.close();
    }

}
