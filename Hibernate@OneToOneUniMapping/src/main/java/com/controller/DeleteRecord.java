package com.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			
			Girl g = b.getGirl();
			
			if(g != null) {
				b.setGirl(null);
				et.begin();
				em.remove(g);
				et.commit();
				System.out.println("Girl Record Deleted");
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
