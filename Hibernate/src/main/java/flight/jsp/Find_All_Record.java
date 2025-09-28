package flight.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Find_All_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Query q = em.createQuery("select f from Flight f");
		
		List<Flight> l = q.getResultList();
		
		if(! l.isEmpty()) {
			for(Flight f : l) {
				System.out.println(f.getFlight_No() + " " + f.getOrigin() + " " + f.getDestination() + " " + f.getDeparture() + " " + f.getArrival() + " " + f.getFrequency());
			}
		}
		else {
			System.out.println("Record Not Found");
		}
	}
} 
