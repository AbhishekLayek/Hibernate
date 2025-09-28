package flight.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Create_Table {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Flight f1 = new Flight();
		
		f1.setFlight_No(316);
		f1.setOrigin("Kolkata");
		f1.setDestination("Bangalore");
		f1.setDeparture("15:50");
		f1.setArrival("20:15");
		f1.setFrequency("Daily");
		
		et.begin();
		em.persist(f1);
		et.commit();
	}
}
