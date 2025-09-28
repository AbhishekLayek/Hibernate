package flight.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Delete_All_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		et.begin();
		Query q = em.createQuery("delete from Flight f");
		
		int n = q.executeUpdate();
		et.commit();
		
		if(n != 0) {
			System.out.println(n + " Record Deleted");
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
