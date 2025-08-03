package com.bs;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class EmpEntery {
	public static void main(String[] args) {

		Session session = Utility.getSessionFactory().openSession();

		session.save(new Employee(38, "aaa", 50000, "se", "dev"));
		session.save(new Employee(48, "bbb", 60000, "se", "qa"));
		session.save(new Employee(58, "ccc", 65000, "sse", "dev"));
		session.save(new Employee(68, "ddd", 55000, "sse", "qa"));
		session.save(new Employee(78, "eee", 45000, "ase", "qa"));
		session.save(new Employee(89, "fff", 160000, "tl", "dev"));
		Transaction transaction = session.beginTransaction();
		transaction.commit();
		session.close();
		System.out.println("Data Stored...");
	}

}