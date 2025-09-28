package country.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Country c = new Country();
		
		c.setCountry_code(91);
		c.setCountry_name("India");
		c.setPopulation("1.42 Billion");
		
		Capital cap = new Capital();
		cap.setPin_code(110003);
		cap.setCapital_name("Delhi");
		
		c.setCap(cap);
		
		et.begin();
		em.persist(c);
		em.persist(cap);
		et.commit();
	}
}
