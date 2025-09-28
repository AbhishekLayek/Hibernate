package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Insert_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Student s1 = new Student();
		
		s1.setId(101);
		s1.setName("Abhishek Layek");
		s1.setEmail("abhisheklayek57@gmail.com");
		s1.setPassword("Abhi@1519");
		
		Student s2 = new Student();
		
		s2.setId(102);
		s2.setName("Raktim Patra");
		s2.setEmail("raktimpatra67@gmail.com");
		s2.setPassword("Rak123");
		
		et.begin();
		em.persist(s1);
		em.persist(s2);
		et.commit();
	}
}
