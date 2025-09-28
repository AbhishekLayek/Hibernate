package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Girl g = em.find(Girl.class, 1);
		
		if(g != null) {
			Boy b = g.getBoy();
			
			if(b != null) {
				b.setEmail("abhisheklayek57@gmail.com");
				
				// Update Boy Data
				
				et.begin();
				em.merge(b);
				et.commit();
				
				System.out.println("Boy Record Updated");
			}
			else{
				System.out.println("Boy Record Not Found");
			}
		}
		else {
			System.out.println("Girl Record Not Found");
		}
	}
}
