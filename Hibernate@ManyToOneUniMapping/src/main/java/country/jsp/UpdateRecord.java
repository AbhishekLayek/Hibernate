package country.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		States s = em.find(States.class, 700001);
		
		if(s != null) {
			Country c = s.getC();
			
			if(c != null) {
				c.setPopulation("1.44 Billion");
				
				et.begin();
				em.merge(c);
				et.commit();
				
				System.out.println("Country Record Updated");
			}
			else {
				System.out.println("Country Record Not Find");
			}
		}
	}
}
