package com.pack1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Delete {
	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createentityManager = createEntityManagerFactory.createEntityManager();
		EntityTransaction transcation= createentityManager.getTransaction();
		Emp emp=createentityManager.find(Emp.class,52);
		transcation.begin();
		createentityManager.remove(emp);
		transcation.commit();
		createentityManager.close();
		System.out.println("Delete");
		createEntityManagerFactory.close();
	}
}
