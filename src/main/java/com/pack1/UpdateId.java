package com.pack1;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import jakarta.persistence.Id;
import jakarta.persistence.Persistence;

public class UpdateId {

	public static void main(String[] args) {
		EntityManagerFactory createEntityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager createEntityManager = createEntityManagerFactory.createEntityManager();
		EntityTransaction transaction = createEntityManager.getTransaction();
		
		transaction.begin();
		
		Emp e1=createEntityManager.find(Emp.class,53);
		
		Emp e2=new Emp();
		e2.setAge(e1.getAge());
		e2.setName(e1.getName());
		e2.setId(100);
		
		createEntityManager.persist(e2);
		createEntityManager.remove(e1);
		transaction.commit();
		

	}

}



