package flight.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Update_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Flight f1 = em.find(Flight.class, 316);
		
		if(f1 != null) {
			System.out.println("Before The Record Is: ");
			System.out.println(f1.getFlight_No() + " " + f1.getOrigin() + " " + f1.getDestination() + " " + f1.getDeparture() + " " + f1.getArrival() + " " + f1.getFrequency());
			
			f1.setDeparture("15:20");
			f1.setArrival("17:15");
			f1.setFrequency("Daily");
			
			et.begin();
			Flight f2 = em.merge(f1);
			et.commit();
			
			System.out.println("After The Record Is: ");
			System.out.println(f2.getFlight_No() + " " + f2.getOrigin() + " " + f2.getDestination() + " " + f2.getDeparture() + " " + f2.getArrival() + " " + f2.getFrequency());
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}
}
