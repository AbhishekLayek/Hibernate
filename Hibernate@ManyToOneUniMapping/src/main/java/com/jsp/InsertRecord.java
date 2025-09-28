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
		
		// Create Girl Object
		Girl g = new Girl();
		
		g.setId(1);
		g.setName("Mia");
		g.setInstaid("mia69");
		
		// Create Boy Object
		Boy b1 = new Boy();
		
		b1.setId(101);
		b1.setName("Sunil");
		b1.setEmail("sunil69@gmail.com");
		b1.setPassword("S123");
		b1.setMob(9824541217L);
		b1.setEx("Sumona");
		b1.setGirl(g);
		
		
		Boy b2 = new Boy();
		b2.setId(102);
		b2.setName("Shibam");
		b2.setEmail("shibam69@gmail.com");
		b2.setPassword("S123");
		b2.setMob(9814671217L);
		b2.setEx("Riya");
		b2.setGirl(g);
		
		et.begin();
		em.persist(g);
		em.persist(b1);
		em.persist(b2);
		et.commit();
	}
}
