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
		
		Boy b = em.find(Boy.class, 102);
		
		if(b != null) {
			Girl g = b.getGirl();
			
			if(g != null) {
				g.setInstaid("MiaK69");
				
				et.begin();
				em.merge(g);
				et.commit();
				
				System.out.println("Girl Record Updated");
			}
			else {
				System.out.println("Girl Record Not Found");
			}
		}
		else {
			System.out.println("Boy Record Not Found");
		}
	}
}
