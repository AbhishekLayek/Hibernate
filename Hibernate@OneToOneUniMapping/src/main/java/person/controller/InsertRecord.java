package person.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class InsertRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Person p = new Person();
		p.setId(101);
		p.setName("Abhishek Layek");
		p.setGender("Male");
		p.setMob(8101541095L);
		
		Adharcard adhar = new Adharcard();
		adhar.setAdhar_no(499092012290L);
		adhar.setAddress("Bankura,West Bengal");
		adhar.setPassword("Abhi@1519");
		
		p.setAdhar(adhar);
		
		et.begin();
		em.persist(p);
		em.persist(adhar);
		et.commit();
	}
}
