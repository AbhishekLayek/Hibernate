package com.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// Create Boy Object And Set The Values
		Boy b = new Boy();
		b.setId(101);
		b.setName("Abhishek");
		b.setEmail("abhisheklayek57@gmail.com");
		b.setPassword("Abhi@1519");
		b.setMob(8101541095L);
		
		// Create Girl Object And Set Values
		Girl g = new Girl();
		g.setId(1);
		g.setName("Kiara Advani");
		g.setInstaid("kiaraadvani");
		
		b.setGirl(g);
		
		// Insert Records
		et.begin();
		em.persist(b);
		em.persist(g);
		et.commit();
	}
}
