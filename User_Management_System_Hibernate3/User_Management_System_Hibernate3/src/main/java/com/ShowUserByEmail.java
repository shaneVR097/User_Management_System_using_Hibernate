package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class ShowUserByEmail {
	public static void main(String[] args) {
		String show = "SELECT user FROm UserInformation user where user.eml=?1";
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query q= em.createQuery(show);
		System.out.println("Enter user-email to show user-details:\n");
		q.setParameter(1, sc.next());
		
		UserInformation res = (UserInformation) q.getSingleResult();
		if(res!=null) 
			System.out.print("User Found !! "+res.printDetails());
		else
			System.out.println("User Not Found !!");
		em.close();
		sc.close();
		
	}
}
