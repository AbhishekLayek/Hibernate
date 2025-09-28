package com.jsp;

import java.util.Iterator;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		List<Boy> listofboy = em.createQuery("select b from Boy b").getResultList();
		
		if(! listofboy.isEmpty()) {
			Girl girl = null;
			for(Boy b : listofboy) {
				List<Girl> listofgirl = b.getGirl();
				
				if(! listofgirl.isEmpty() && listofgirl != null) {
					Iterator<Girl> i = listofgirl.iterator();
					
					while(i.hasNext()) {
						Girl g = i.next();
						if(g.getId() == 2) {
							girl = g;
							i.remove();
						}
					}
				}
			}
			
			// Delete record
			
			et.begin();
			em.remove(girl);
			et.commit();
			
			System.out.println("Girl Record Deleted");
		}
		else {
			System.out.println("Boy List Not found");
		}
	}
}
