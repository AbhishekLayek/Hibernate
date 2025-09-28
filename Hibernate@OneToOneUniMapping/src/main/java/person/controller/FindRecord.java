package person.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Person p = em.find(Person.class, 101);
		
		if(p != null) {
			System.out.println("Person Record: ");
			System.out.println(p.getId() + " " + p.getName() + " " + p.getGender() + " " + p.getMob());
			
			Adharcard adhar = p.getAdhar();
			
			if(adhar != null) {
				System.out.println("Adhar Record: ");
				System.out.println(adhar.getAdhar_no() + " " + adhar.getAddress() + " " + adhar.getPassword());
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
