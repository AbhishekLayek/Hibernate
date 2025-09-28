package country.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Query q = em.createQuery("select s from States s");
		
		List<States> listofstates = q.getResultList();
		
		if(! listofstates.isEmpty()) {
			Country c = null;
			
			for(States s : listofstates) {
				c = s.getC();
				s.setC(null);
			}
			if(c != null) {
				et.begin();
				em.remove(c);
				et.commit();
				
				System.out.println("Country Record Deleted");
			}
			else {
				System.out.println("Country Record Not Found");
			}
		}
		else {
			System.out.println("States Record Not Found");
		}
	}
}
