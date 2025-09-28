package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Find_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		Student s = em.find(Student.class, 101);
		
		if(s != null) {
			System.out.println("The Record Is: ");
			System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getPassword());
		}
		
		else {
			System.out.println("Record Not Found");
		}
	}
}
