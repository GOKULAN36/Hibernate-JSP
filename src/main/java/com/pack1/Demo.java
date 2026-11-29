package com.pack1;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Persistence;

@Entity
class Emp{
	

	public Emp() {
		super();
	}

	String name;
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", age=" + age + "]";
	}

	@Id
	
	int id;
	
	int age;
	
	public Emp(String name, int age) {
		
		this.name = name;
		this.age = age;
	}
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}
	
}

public class Demo
{
	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("gl");
		EntityManager entityManager= entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Emp e1=new Emp("abi",22);
		Emp e2=new Emp("ajay",21);
		Emp e3=new Emp("kavi",22);
		
		transaction.begin();
		
		List<Emp> asList = Arrays.asList(e1,e2,e3);
		
		for(Emp e :asList) {
			entityManager.persist(e);
		}
		transaction.commit();
		
		entityManager.close();
		entityManagerFactory.close();
		System.out.println("Inserted SuccessFully");
	}
}