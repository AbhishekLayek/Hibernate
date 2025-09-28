package car.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car c = new Car();
		
		c.setId(101);
		c.setName("Rolls-Royce");
		c.setColor("Black");
		c.setPrice("9 CR");
		
		Engine e = new Engine();
		e.setId(1);
		e.setCapacity("6750 CC");
		e.setRpm(700);
		
		c.setEng(e);
		
		et.begin();
		em.persist(c);
		em.persist(e);
		et.commit();
	}
}
