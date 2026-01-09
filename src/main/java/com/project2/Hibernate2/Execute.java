package com.project2.Hibernate2;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
public class Execute {
	public static void main(String[] args) {
		try {
		System.out.println("Click 1 to Insert Records");
		System.out.println("Click 2 to Update Records");
		System.out.println("Click 3 to Delete Records");
		System.out.println("Click 4 to Fetch/Retrive Records");
		InputStreamReader isr=new InputStreamReader(System.in);
		BufferedReader br=new BufferedReader(isr);
		int option=Integer.parseInt(br.readLine());
		switch(option) {
			case 1:{
				System.out.println("Enter Customer Id: ");
				Integer custId=Integer.parseInt(br.readLine()) ;
				System.out.println("Enter Customer Name: ");
				String custName=br.readLine();
				System.out.println("Enter Customer Department: ");
				String custDept=br.readLine();
				System.out.println("Enter Customer Email: ");
				String custEmail=br.readLine();
				System.out.println("Enter Customer Salary: ");
				//String sal=br.readLine();
				Double custSalary=Double.parseDouble(br.readLine());
				Customer c1=new Customer();
				c1.setCustId(custId);
				c1.setCustName(custName);
				c1.setCustDept(custDept);
				c1.setCustEmail(custEmail);
				c1.setCustSalary(custSalary);
				SessionFactory sf=HBConfig.getsf();
				Session ses=sf.openSession();
				Transaction tx=ses.beginTransaction();
				ses.persist(c1);
				tx.commit();
				ses.clear();
				sf.close();
				break;
			}
			case 2:{
				System.out.println("Enter Customer Id: ");
				Integer custId=Integer.parseInt(br.readLine()) ;
				System.out.println("Enter New Customer Name: ");
				String custName=br.readLine();
				System.out.println("Enter New Customer Department: ");
				String custDept=br.readLine();
				System.out.println("Enter New Customer Email: ");
				String custEmail=br.readLine();
				System.out.println("Enter New Customer Salary: ");
				//String sal=br.readLine();
				Double custSalary=Double.parseDouble(br.readLine());
				Customer c1=new Customer();
				c1.setCustId(custId);
				c1.setCustName(custName);
				c1.setCustDept(custDept);
				c1.setCustEmail(custEmail);
				c1.setCustSalary(custSalary);
				SessionFactory sf=HBConfig.getsf();
				Session ses=sf.openSession();
				Transaction tx=ses.beginTransaction();
				//ses.persist(c1);
				ses.saveOrUpdate(c1);
				tx.commit();
				ses.clear();
				sf.close();
				break;
			}
			case 3:{
				System.out.println("Enter Customer Id: ");
				Integer custId=Integer.parseInt(br.readLine()) ;
				Customer c1=new Customer();
				c1.setCustId(custId);
				SessionFactory sf=HBConfig.getsf();
				Session ses=sf.openSession();
				Transaction tx=ses.beginTransaction();
				//ses.persist(c1);
				//ses.saveOrUpdate(c1);
				ses.delete(c1);
				tx.commit();
				ses.clear();
				sf.close();
				break;
			}
			case 4:{
				System.out.println("Enter Customer Id: ");
				Integer custId=Integer.parseInt(br.readLine()) ;
//				Customer c1=new Customer();
//				c1.setCustId(custId);
				SessionFactory sf=HBConfig.getsf();
				Session ses=sf.openSession();
				//Transaction tx=ses.beginTransaction();
				//ses.persist(c1);
				//ses.saveOrUpdate(c1);
				//ses.delete(c1);
				Customer c2=ses.get(Customer.class, custId);
				System.out.println("Customer Id: "+ c2.getCustId());
				System.out.println("Customer Name: "+ c2.getCustName());
				System.out.println("Customer Email: "+ c2.getCustEmail());
				System.out.println("Customer Department: "+ c2.getCustDept());
				System.out.println("Customer Salary: "+ c2.getCustSalary());
				//tx.commit();
				ses.clear();
				sf.close();
				break;	
			}
		}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
}

