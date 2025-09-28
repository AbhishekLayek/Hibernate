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
		
		Boy b = em.find(Boy.class, 101);
		
		if(b != null) {
			
			List<Girl> listofgirl = b.getGirl();
			
			if(! listofgirl.isEmpty() && listofgirl != null) {
				
				Girl girl = null;
				Iterator<Girl> i = listofgirl.iterator();
				
				while(i.hasNext()) {
					Girl g = i.next();
					
					if(g.getId() == 3) {
						girl = g;
						i.remove();
					}
				}
				
				if(girl != null) {
					
					// Delete
					
					et.begin();
					em.remove(girl);
					et.commit();
					
					System.out.println("Girl Record Deleted");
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
