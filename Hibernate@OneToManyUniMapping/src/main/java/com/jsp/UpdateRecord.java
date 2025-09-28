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
		
		Boy b = em.find(Boy.class, 101); // b can contain Boy Object or null
		
		if(b != null) {
			List<Girl> listofgirls= b.getGirls(); // listofgirl can be empty Or it can store null values
			
			if(! listofgirls.isEmpty() && listofgirls != null) {
				for(Girl g : listofgirls) {
					if(g.getId() == 1) {
						g.setInstaid("bipasa12");
						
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
