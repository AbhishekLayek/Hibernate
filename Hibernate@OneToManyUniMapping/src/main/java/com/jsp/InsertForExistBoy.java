package com.jsp;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertForExistBoy {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// Find Boy Object
		Boy b = em.find(Boy.class, 101);  // b can contain object or null
		
		if(b != null) {
			
			// Create A New Girl Object
			Girl g = new Girl();
			
			g.setId(3);
			g.setName("Prachi Desai");
			g.setInstaid("instaprachi");
			
			
			List<Girl> listofgirl = b.getGirls();
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				
				// Add The Girl Object In The ArrayList
				listofgirl.add(g);
				
				// Set The New List
				b.setGirls(listofgirl);

				System.out.println("New Girl Record Inserted");
			}
			else {
				// Create New List
				ArrayList<Girl> newlistofgirl = new ArrayList();
				newlistofgirl.add(g);
				b.setGirls(newlistofgirl);
				
				System.out.println("Girl Record Inserted");
			}
			et.begin();
			em.persist(g);
			em.merge(b);
			et.commit();
		}
		else {
			System.out.println("Boy Record Not Found");
		}
	}
}
