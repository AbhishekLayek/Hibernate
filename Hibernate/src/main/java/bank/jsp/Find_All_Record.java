package bank.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import flight.jsp.Flight;

public class Find_All_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Query q = em.createQuery("select b from Bank b");
		
		List<Bank> l = q.getResultList();
		
		if(! l.isEmpty()) {
			for(Bank b : l) {
				System.out.println(b.getAcc_no() + " " + b.getUser_name() + " " + b.getMob() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getAcc_type() + " " + b.getBalance());
			}
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
