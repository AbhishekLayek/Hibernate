package country.controller;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class CreateTable {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		System.out.println(emf);
		System.out.println("Table Created");
	}
}
