package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		List<Boy> listofboy = em.createQuery("select b from Boy b").getResultList();
		
		if(! listofboy.isEmpty() && listofboy != null) {
			for(Boy b : listofboy) {
				System.out.println("Boy Record: ");
				System.out.println(b.getId() + " " + b.getName() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getMob());
				
				List<Girl> listofgirl = b.getGirl();
				
				if(! listofgirl.isEmpty() && listofgirl != null) {
					System.out.println("Girl Record For " + b.getName());
					
					for(Girl g : listofgirl) {
						System.out.println(g.getId() + " " + g.getName() + " " + g.getInstaid());
					}
				}
				else {
					System.out.println("Girl List Not Found");
				}
			}
		}
		else {
			System.out.println("Boy List Not Found");
		}
	}
}
