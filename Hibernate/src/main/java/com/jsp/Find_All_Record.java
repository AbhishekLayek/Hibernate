package com.jsp;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class Find_All_Record {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		
		// Custom Query
		Query q = em.createQuery("select s from Student s");
		
		List<Student> al = q.getResultList();
		
		if(! al.isEmpty()) {
			for(Student s : al) {
				System.out.println(s.getId() + " " + s.getName() + " " + s.getEmail() + " " + s.getPassword());
			}
		}
		else {
			System.out.println("Record Not Found");
		}
	}
}
