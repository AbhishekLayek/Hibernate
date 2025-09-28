package bank.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Create_Table {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		
		EntityManager em = emf.createEntityManager();
		
		EntityTransaction et = em.getTransaction();
		
		Bank b1 = new Bank();
		
		b1.setAcc_no(40392689038L);
		b1.setUser_name("Abhishek Layek");
		b1.setMob(8101541095L);
		b1.setEmail("abhisheklayek57@gmail.com");
		b1.setPassword("Abhi@1519");
		b1.setAcc_type("Savings");
		b1.setBalance(30000L);
		
		Bank b2 = new Bank();
		
		b2.setAcc_no(50392689056L);
		b2.setUser_name("Raktim Patra");
		b2.setMob(7054689452L);
		b2.setEmail("raktim50@gmail.com");
		b2.setPassword("Rak123");
		b2.setAcc_type("Savings");
		b2.setBalance(80000L);
		
		et.begin();
		em.persist(b1);
		em.persist(b2);
		et.commit();
	}
}
