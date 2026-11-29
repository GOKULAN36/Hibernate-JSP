package com.pack1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Update_Merge {
	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createEntityManager = createEntityManagerFactory.createEntityManager();
		Emp emp = createEntityManager.find(Emp.class, 54);
		createEntityManager.close();
		emp.setName("loki");
		EntityManager createEntityManager2 = createEntityManagerFactory.createEntityManager();
		createEntityManager2.merge(emp);
		EntityTransaction transaction = createEntityManager2.getTransaction();
		transaction.begin();
		transaction.commit();
		createEntityManager2.close();
		createEntityManagerFactory.close();
		System.out.println(" Updated  ");
	}
}
