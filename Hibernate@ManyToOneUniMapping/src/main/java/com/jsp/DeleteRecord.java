package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createQuery("select b from Boy b");
		
		List<Boy> listofboy = q.getResultList();
		
		if(! listofboy.isEmpty()) {
			Girl g = null;
			
			for(Boy b : listofboy) {
				if(b.getGirl().getId() == 1) {
					g = b.getGirl();
					b.setGirl(null);
				}
			}
			if(g != null) {
				et.begin();
				em.remove(g);
				et.commit();
			}
			else {
				System.out.println("Girl record Not Found");
			}
		}
		else {
			System.out.println("Boy Records Not Found");
		}
	}
}
