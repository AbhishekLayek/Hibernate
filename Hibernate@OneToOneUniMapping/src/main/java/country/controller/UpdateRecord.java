package country.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Country c = em.find(Country.class, 91);
		
		if(c != null) {
			Capital cap = c.getCap();
			
			if(cap != null) {
				cap.setCapital_name("New Delhi");
				
				et.begin();
				em.merge(cap);
				et.commit();
				
				System.out.println("Capital Record Updated");
			}
			else {
				System.out.println("Capital Record Not Found");
			}
		}
		else {
			System.out.println("Country Record Not Found");
		}
	}
}
