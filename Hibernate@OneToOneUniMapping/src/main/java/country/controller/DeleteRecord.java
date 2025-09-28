package country.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Country c = em.find(Country.class, 91);
		
		if(c != null) {
			Capital cap = c.getCap();
			
			if(cap != null) {
				c.setCap(null);
				
				et.begin();
				em.remove(cap);
				et.commit();
				
				System.out.println("Capital Record Deleted");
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
