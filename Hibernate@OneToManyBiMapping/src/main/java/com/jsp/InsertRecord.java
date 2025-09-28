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
		b.setName("Akash");
		b.setEmail("akash1@gmail.com");
		b.setPassword("Akash123");
		b.setMob(8141561976L);
		
		// Create Girl Object
		
		Girl g1 = new Girl();
		g1.setId(1);
		g1.setName("Riya");
		g1.setInstaid("riya12");
		g1.setBoy(b);
		
		Girl g2 = new Girl();
		g2.setId(2);
		g2.setName("Shreya");
		g2.setInstaid("yourshreya");
		g2.setBoy(b);
		
		Girl g3 = new Girl();
		g3.setId(3);
		g3.setName("Priya");
		g3.setInstaid("priya12");
		g3.setBoy(b);
		
		// Save The Data
		
		et.begin();
		em.persist(b);
		em.persist(g1);
		em.persist(g2);
		em.persist(g3);
		et.commit();
		
		System.out.println("Data Inserted");
	}
}
