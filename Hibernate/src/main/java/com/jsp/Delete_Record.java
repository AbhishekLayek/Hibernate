package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Delete_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, 102);
		
		if(s != null) {
			System.out.println("Before Delete: ");
			System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getPassword());
			
			et.begin();
			em.remove(s);
			et.commit();
			
			System.out.println("Record Deleted");
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
