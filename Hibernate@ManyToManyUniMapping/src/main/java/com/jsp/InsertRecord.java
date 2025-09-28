package com.jsp;

import java.util.Arrays;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// Create Girl Object
		
		Girl g1 = new Girl();
		g1.setId(1);
		g1.setName("Riya");
		g1.setInstaid("riya12");
		
		Girl g2 = new Girl();
		g2.setId(2);
		g2.setName("Shreya");
		g2.setInstaid("shreya1");
		
		Girl g3 = new Girl();
		g3.setId(3);
		g3.setName("Priya");
		g3.setInstaid("priya20");
		
		// Create Boy Object
		
		Boy b1 = new Boy();
		b1.setId(101);
		b1.setName("Rakesh");
		b1.setEmail("rakesh12@gmail.com");
		b1.setPassword("Rakesh123");
		b1.setMob(9101541096L);
		
		List<Girl> listofgirl1 = Arrays.asList(g1, g2, g3);
		
		b1.setGirl(listofgirl1);
		
		Boy b2 = new Boy();
		b2.setId(102);
		b2.setName("Raj");
		b2.setEmail("raj12@gmail.com");
		b2.setPassword("Raj@123");
		b2.setMob(8141541076L);
		
		List<Girl> listofgirl2 = Arrays.asList(g1, g2);
		
		b2.setGirl(listofgirl2);
		
		// Save The Data
		
		et.begin();
		em.persist(g1);
		em.persist(g2);
		em.persist(g3);
		em.persist(b1);
		em.persist(b2);
		et.commit();
		
		System.out.println("Record Inserted");
	}
}
