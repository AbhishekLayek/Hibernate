package country.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Country c = em.find(Country.class, 91);
		
		if(c != null) {
			System.out.println("Country Record: ");
			System.out.println(c.getCountry_code() + " " + c.getCountry_name() + " " + c.getPopulation());
			
			Capital cap = c.getCap();
			
			if(cap != null) {
				System.out.println("Capital Record: ");
				System.out.println(cap.getPin_code() + " " + cap.getCapital_name());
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
