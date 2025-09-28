package flight.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Delete_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Flight f = em.find(Flight.class, 410);
		
		if(f != null) {
			System.out.println("Before The Record Is: ");
			System.out.println(f.getFlight_No() + " " + f.getOrigin() + " " + f.getDestination() + " " + f.getDeparture() + " " + f.getArrival() + " " + f.getFrequency());
			
			et.begin();
			em.remove(f);
			et.commit();
			
			System.out.println("Record Deleted");
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}	
}
	
