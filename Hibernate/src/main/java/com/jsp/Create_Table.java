package com.jsp;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class Create_Table {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		System.out.println(emf);
	}
}
