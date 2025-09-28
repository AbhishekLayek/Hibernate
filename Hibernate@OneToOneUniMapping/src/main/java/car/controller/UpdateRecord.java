package car.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Car c = em.find(Car.class, 101);
		
		if(c != null) {
			Engine e = c.getEng();
			
			if(e != null) {
				e.setRpm(1000);
				
				et.begin();
				em.merge(e);
				et.commit();
				
				System.out.println("Engine Record Updated");
			}
			else {
				System.out.println("Engine Record Not Found");
			}
		}
		else {
			System.out.println("Car Record Not Found");
		}
	}
}
