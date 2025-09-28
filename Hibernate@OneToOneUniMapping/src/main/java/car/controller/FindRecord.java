package car.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class FindRecord {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		Car c = em.find(Car.class, 101);
		
		if(c != null) {
			System.out.println("The Car Record Is: ");
			System.out.println(c.getId() + " " + c.getName() + " " + c.getColor() + " " + c.getPrice());
			
			Engine e = c.getEng();
			
			if(e != null) {
				System.out.println("The Engine Record Is: ");
				System.out.println(e.getId() + " " + e.getCapacity() + " " + e.getRpm());
			}
			else {
				System.out.println("Engine Record Not Found");
			}
		}
		else {
			System.out.println("Car Record Not Found");
		}
	}
}
