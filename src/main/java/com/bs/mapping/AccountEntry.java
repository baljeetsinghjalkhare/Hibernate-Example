package com.bs.mapping;
import org.hibernate.Session;
import org.hibernate.Transaction;

//import com.bs.Utility;
public class AccountEntry {

	public static void main(String[] args)
	{
	Session ss=com.bs.Utility.getSessionFactory().openSession();
	Transaction tr=ss.beginTransaction();
	Account ac1=new Account("a101","SBI","Indore",new Emp(101));
	Account ac2=new Account("a102","HDFC","Bhopal",new Emp(101));
	Account ac3=new Account("a103","ICICI","Delhi",new Emp(102));
	Account ac4=new Account("a104","BOB","Indore",new Emp(102));
	Account ac5=new Account("a105","BOI","Bhopal",new Emp(102));
	Account ac6=new Account("a106","AXIS","Delhi",new Emp(103));

    ss.save(ac1);
    ss.save(ac2);
    ss.save(ac3);
    ss.save(ac4);
    ss.save(ac5);
    ss.save(ac6);
    
    tr.commit();
    ss.close();
    
    System.out.println("Account data Store  succesfully");
	}
}
