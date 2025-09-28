package bank.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Find_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Bank b = em.find(Bank.class, 40392689038L);
		
		if(b != null) {
			System.out.println("The Record Is: ");
			System.out.println(b.getAcc_no() + " " + b.getUser_name() + " " + b.getMob() + " " + b.getEmail() + " " + b.getPassword() + " " + b.getAcc_type() + " " + b.getBalance());
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}
}
