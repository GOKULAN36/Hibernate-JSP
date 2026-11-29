package com.pack1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Update_merger2 {
	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createEntityManager = createEntityManagerFactory.createEntityManager();
		Emp emp=createEntityManager.find(Emp.class, 120);
		emp.setName("Thanos");
		EntityManager createEntityManager2 = createEntityManagerFactory.createEntityManager();
		EntityTransaction transaction = createEntityManager.getTransaction();
		transaction.begin();
		createEntityManager2.merge(emp);
		transaction.commit();
		System.out.println("Updated ....");
	}
}
