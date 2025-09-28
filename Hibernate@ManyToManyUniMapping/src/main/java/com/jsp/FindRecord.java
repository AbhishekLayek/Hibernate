package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			System.out.println("Boy Record: ");
			System.out.println(b.getId() + " " + b.getName() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getMob());
			
			List<Girl> listofgirl = b.getGirl();
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				System.out.println("Girl Record: ");
				
				for(Girl g : listofgirl) {
					System.out.println(g.getId() + " " + g.getName() + " " + g.getInstaid());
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
