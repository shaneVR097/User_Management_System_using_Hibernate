package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateEmailByID {
	public static void main(String[] args) {
//		String updt = "UPDATE UserInformation user set user.eml=?1 where user.id=?2";
		Scanner sc = new Scanner(System.in);
		EntityManagerFactory emf= Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		System.out.println("Enter user-id to find & update user-email:\n");
		UserInformation ui = em.find(UserInformation.class, sc.nextInt());
		if(ui!=null) {
			System.out.println("Enter email-id:\n");
			ui.setEml(sc.next());
		} else
			System.out.println("User Not Found !!");
		et.commit();
		em.close();
		sc.close();
	}

}
