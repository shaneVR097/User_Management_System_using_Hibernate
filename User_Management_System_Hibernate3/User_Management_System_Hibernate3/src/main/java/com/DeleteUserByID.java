package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteUserByID {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		
		System.out.println("Enter User-id to remove: ");
		UserInformation ui = em.find(UserInformation.class, sc.nextInt());
		if(ui!=null) {
			em.remove(ui);
			System.out.println("Data Deletion Successful !!");
		} else 
			System.out.println("Data Deletion Failed !!");
		et.commit();
		em.close();
		sc.close();
	}
}
