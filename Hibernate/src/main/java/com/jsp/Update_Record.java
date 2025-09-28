package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Update_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, 101);
		
		if(s != null) {
			System.out.println("Before Update: ");
			System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getPassword());
			
			s.setEmail("abhisheklayek86@gmail.com");
			
			et.begin();
			Student s1 = em.merge(s);
			et.commit();
			
			System.out.println("After Update: ");
			System.out.println(s1.getId() + " " + s1.getName() + " " + s1.getEmail() + " " + s1.getPassword());
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
