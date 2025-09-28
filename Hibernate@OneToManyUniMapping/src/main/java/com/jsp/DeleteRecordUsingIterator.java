package com.jsp;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecordUsingIterator {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			List<Girl> listofgirl = b.getGirls();
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				Iterator<Girl> i = listofgirl.iterator();
				
				if(i.hasNext()) {
					Girl g = i.next();
					if(g.getId() == 1) {
						i.remove();   // Remove Girl Object From List
						
						et.begin();
						em.remove(g);
						et.commit();
						
						System.out.println("Girl Record Deleted");
					}
				}
			}
			else {
				System.out.println("Girl List Not Found");
			}
		}
		else {
			System.out.println("Boy Record Not Found");
		}
	}
}
