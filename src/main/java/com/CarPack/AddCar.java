package com.CarPack;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AddCar {

	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createEntityManager = createEntityManagerFactory.createEntityManager();
		EntityTransaction transaction = createEntityManager.getTransaction();
		
		Car c = new Car();
		c.setName("Baleno");
		c.setNum(123);

		Engine e = new Engine();
		e.setBrand("suzuki");
		e.setCC(999);

		c.setE(e);

		transaction.begin();
		createEntityManager.persist(c);
		transaction.commit();
		
		System.out.println(" Added ");

	}

}
