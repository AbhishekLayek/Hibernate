package country.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		// Create Country Object
		Country c = new Country();
		c.setCountry_code(91);
		c.setCountry_name("India");
		c.setPopulation("1.42 Billion");
		
		// Create State Object
		States s1 = new States();
		s1.setPincode(700001);
		s1.setState_name("West Bengal");
		s1.setCapital("Kolkta");
		s1.setC(c);
		
		States s2 = new States();
		s2.setPincode(800001);
		s2.setState_name("Karnatak");
		s2.setCapital("Bangalore");
		s2.setC(c);
		
		States s3 = new States();
		s3.setPincode(900001);
		s3.setState_name("Maharastra");
		s3.setCapital("Mumbai");
		s3.setC(c);
		
		et.begin();
		em.persist(c);
		em.persist(s1);
		em.persist(s2);
		em.persist(s3);
		et.commit();
	}
}
