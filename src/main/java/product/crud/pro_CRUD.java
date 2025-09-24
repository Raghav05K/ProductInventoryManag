package product.crud;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import product.entity.Product;
import product.utility.Pro_Utility;

public class pro_CRUD {
	
public void addData() {
		
		SessionFactory factory=Pro_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Product p=new Product();
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter Product Name :");
		String n=sc.next();
		p.setName(n);
		
		System.out.println("Enter Manufacturer Name:");
		String m=sc.next();
		p.setManufacturer(m);
		
		System.out.println("Enter Product Price :");
		double pp=sc.nextDouble();
		p.setPrice(pp);
		
		System.out.println("Enter Quantity :");
		int q=sc.nextInt();
		p.setQuantity(q);
		
		session.persist(p);
		transaction.commit();
		session.close();
		
	}
	
	public void getAllProduct() {
		SessionFactory factory=Pro_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		List<Product> pList=session.createQuery("select a FROM Product a" ,Product.class).getResultList();
		
		pList.stream().forEach(k->System.out.println(k));
		
		transaction.commit();
		session.close();
	}
	
	public void update() {
		
		SessionFactory factory = Pro_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Product p =new Product();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Id to Update Quantity:");
		int i=sc.nextInt();
		Product pr=session.find(Product.class, i);
		
		System.out.println("Enter Quantity to Update :");
		int q=sc.nextInt();
		pr.setQuantity(q);
		
		session.persist(pr);
		transaction.commit();
		session.close();
		
	}
	
	public void delete() {
		
		SessionFactory factory = Pro_Utility.getSessionFactory();
		Session session=factory.openSession();
		Transaction transaction=session.beginTransaction();
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Id to Delete Product :");
		int i=sc.nextInt();
		Product p=session.find(Product.class, i);
		
		session.remove(p);
		transaction.commit();
		session.close();
		
	}

}
