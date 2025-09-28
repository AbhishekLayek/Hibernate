package flight.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Find_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Flight f = em.find(Flight.class, 316);
		
		if(f != null) {
			System.out.println("Before The Record Is: ");
			System.out.println(f.getFlight_No() + " " + f.getOrigin() + " " + f.getDestination() + " " + f.getDeparture() + " " + f.getArrival() + " " + f.getFrequency());
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}
}
