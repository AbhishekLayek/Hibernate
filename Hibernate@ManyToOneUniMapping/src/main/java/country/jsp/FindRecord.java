package country.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		States s = em.find(States.class, 700001);
		
		if(s != null) {
			System.out.println("State Record: ");
			System.out.println(s.getPincode() + " " + s.getState_name() + " " + s.getCapital());
			
			Country c = s.getC();
			
			if(c != null) {
				System.out.println("Country Record: ");
				System.out.println(c.getCountry_code() + " " + c.getCountry_name() + " " + c.getPopulation());
			}
			else {
				System.out.println("Country Record Not Find");
			}
		}
		else {
			System.out.println("State Record Not Found");
		}
	}
}
