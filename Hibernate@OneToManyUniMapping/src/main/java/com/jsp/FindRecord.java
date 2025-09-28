package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Boy b = em.find(Boy.class, 101);  // b can contain Boy object Or null
		
		if(b != null) {
			System.out.println("Boy Record: ");
			System.out.println(b.getId() + " " + b.getName() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getMob() + " " + b.getEx());
			
			List<Girl> listofgirl = b.getGirls(); // The List can be empty Or The List can store null values
			
			if(!listofgirl.isEmpty() && listofgirl != null) {
				System.out.println("Girls List: ");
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
