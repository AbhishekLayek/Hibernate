package bank.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;


public class Delete_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Bank b = em.find(Bank.class, 50392689056L);
		
		if(b != null) {
			System.out.println("Before The Record Is: ");
			System.out.println(b.getAcc_no() + " " + b.getUser_name() + " " + b.getMob() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getAcc_type() + " " + b.getBalance());
			
			et.begin();
			em.remove(b);
			et.commit();
			
			System.out.println("Record Deleted");
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}
}
