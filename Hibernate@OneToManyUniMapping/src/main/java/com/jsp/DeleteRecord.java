package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Boy b = em.find(Boy.class, 101); // b can contain Boy Object Or null
		
		if(b != null) {
			List<Girl> listofgirl = b.getGirls(); // listofgirl can be empty or it can store null values
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				for(Girl g : listofgirl) {
					if(g.getId() == 2) {
			
						listofgirl.remove(g);     // We Have To Remove The Girl Object From The List
						b.setGirls(listofgirl);
						
						et.begin();
						em.remove(g);
						et.commit();
						
						System.out.println("Girl Record Deleted");
					}
				}   // Here We Might get Exception. To Overcome This Drawback We Will Go For Iterator.
			}
			else {
				System.out.println("Girl List Not Found");
			}
		}
		else {
			System.out.println("Boy Record Not Found");
		}
	}
}
