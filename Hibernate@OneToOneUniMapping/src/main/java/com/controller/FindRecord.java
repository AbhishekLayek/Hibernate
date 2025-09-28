package com.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			System.out.println("The Boy Record Is: ");
			System.out.println(b.getId() + " " + b.getName() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getMob());
			
			Girl g = b.getGirl();
			
			if(g != null) {
				System.out.println("The Girl Record Is: ");
				System.out.println(g.getId() + " " + g.getName() + " " + g.getInstaid());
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
