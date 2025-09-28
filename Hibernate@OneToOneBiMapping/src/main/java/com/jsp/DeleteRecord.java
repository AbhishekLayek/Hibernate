package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Girl g = em.find(Girl.class, 1);
		
		if(g != null) {
			Boy b = g.getBoy();
			
			if(b != null) {
				g.setBoy(null);
				
				// Delete Boy Record
				
				et.begin();
				em.remove(b);
				et.commit();
				
				System.out.println("Boy Record Deleted");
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
