package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Girl g = em.find(Girl.class, 1);
		
		if(g != null) {
			System.out.println("Girl Record: ");
			System.out.println(g.getId() + " " + g.getName() + " " + g.getInstaid());
			Boy b = g.getBoy();
			
			if(b != null) {
				System.out.println("Boy Record: ");
				System.out.println(b.getId() + " " + b.getName() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getMob());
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
