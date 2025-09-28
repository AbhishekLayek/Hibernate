package com.jsp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Update_Record_Dynamically {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Student s = em.find(Student.class, 102);
		
		if(s != null) {
			System.out.println("Before Update: ");
			System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getPassword());
			
			et.begin();
			Query q = em.createQuery("update Student s set name = ?1 , email = ?2 , password = ?3 where id = ?4");
			
			q.setParameter(1, "Raktim");
			q.setParameter(2, "raktimpatra12@gmail.com");
			q.setParameter(3, "Raktim@2000");
			q.setParameter(4, 102);
			
			int n = q.executeUpdate();
			et.commit();
			
			System.out.println(n + " Record Updated");
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
