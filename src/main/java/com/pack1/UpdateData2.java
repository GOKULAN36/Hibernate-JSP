package com.pack1;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class UpdateData2 {

	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createEntityManager = createEntityManagerFactory.createEntityManager();
		EntityTransaction transaction = createEntityManager.getTransaction();
		
		Emp e=new Emp();
		e.setName("laxmi");
		e.setAge(21);
		e.setId(120);
		
		transaction.begin();
		
		createEntityManager.persist(e);
		
		e.setName("vishnu");
		transaction.commit();
	}

}
