package com.jsp;

import java.util.ArrayList;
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
		
		// Create Boy Object
		Boy b = new Boy();
		
		b.setId(101);
		b.setName("Emraan Hashmi");
		b.setEmail("emraanhashmi1@gmail.com");
		b.setPassword("Kiss69");
		b.setMob(9669669912L);
		b.setEx("Mallika Serawat");
		
		// Create Girl Object
		Girl g1 = new Girl();
		
		g1.setId(1);
		g1.setName("Bipasa Basu");
		g1.setInstaid("bipasabasu12");
		
		Girl g2 = new Girl();
		g2.setId(2);
		g2.setName("Esha Gupta");
		g2.setInstaid("eshagupta20");
		
		// Store Girl Objects In List
		List<Girl> al = new ArrayList();
		
		al.add(g1);
		al.add(g2);
		
		b.setGirls(al);
		
		// Save The Data
		et.begin();
		em.persist(b);
		em.persist(g1);
		em.persist(g2);
		et.commit();
	}
}
