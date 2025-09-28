package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// Create Boy Object
		
		Boy b = new Boy();
		b.setId(101);
		b.setName("Abhishek");
		b.setEmail("abhisheklayek86@gmail.com");
		b.setPassword("Abhi@1519");
		b.setMob(8101541095L);
		
		// Create Girl Object
		
		Girl g = new Girl();
		g.setId(1);
		g.setName("Payel");
		g.setInstaid("payel12");
		
		// Girl Mapping
		b.setGirl(g);
		
		// Save The Data
		
		et.begin();
		em.persist(b);
		em.persist(g);
		et.commit();
		
		System.out.println("Record Inserted");
	}
}
