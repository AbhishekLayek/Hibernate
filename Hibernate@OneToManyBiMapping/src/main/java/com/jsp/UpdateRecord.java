package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			
			List<Girl> listofgirl = b.getGirl();
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				
				for(Girl g : listofgirl) {
					if(g.getId() == 3) {
						g.setInstaid("yourpriya");
						
						// Update
						
						et.begin();
						em.merge(g);
						et.commit();
						
						System.out.println("Girl Record Updated");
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
