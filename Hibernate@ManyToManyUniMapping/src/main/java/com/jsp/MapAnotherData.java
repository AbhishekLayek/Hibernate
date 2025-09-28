package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class MapAnotherData {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Boy b = em.find(Boy.class, 102);
		
		if(b != null) {
			
			List<Girl> listofgirl = b.getGirl();
			
			Girl g = em.find(Girl.class, 3);
			
			if(g != null) {
				
				// Map Another Girl
				listofgirl.add(g);
				
				// Update Boy
				et.begin();
				em.merge(b);
				et.commit();
				
				System.out.println("Another Girl Record Mapped");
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
