package person.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p = em.find(Person.class, 101);
		
		if(p != null) {
			Adharcard adhar = p.getAdhar();
			
			if(adhar != null) {
				adhar.setPassword("Abhi@2001");
				et.begin();
				em.merge(adhar);
				et.commit();
				System.out.println("Adhar Record Updated");
			}
			else {
				System.out.println("Adhar Record Not Found");
			}
		}
		else {
			System.out.println("Person Record Not Found");
		}
	}
}
