package com;

import java.util.Scanner;

import javax.persistence.*;

public class InsertUserInfo {
	public static void main(String[] args) {
		Scanner sc = new  Scanner(System.in);
		// s1: loading persistence xml file
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		
		//s2: establishing connection
		//s3: creating platform
		EntityManager em = emf.createEntityManager();
		System.out.println("My persistence.xml file is loaded succesfully !! Its info are:\n"+em.getProperties());
		
		//pre-s4: pre-s4 preparation
		EntityTransaction et = em.getTransaction();
		
		//s4: beginning transaction
		et.begin();
		
		UserInformation ui = new UserInformation();
		System.out.println("Enter user-name: ");
		ui.setNm(sc.next());
		System.out.println("Enter user-email: ");
		ui.setEml(sc.next());
		System.out.println("Enter mobile-no.: ");
		ui.setMb(sc.nextLong());
		System.out.println("Enter user-gender: ");
		ui.setGdr(sc.next());
		
		System.out.print("Info to be inserted: "+ui.toString());
		
		System.out.println("\nbefore persist: "+em.contains(ui));
		
		//s5: perform operation
		em.persist(ui);
		System.out.println("after persist: "+em.contains(ui));
		System.out.println("Data insertion: "+ (em.contains(ui) ?"successful":"unsuessful")+" !!");
		
		//s6: commit transaction
		et.commit();
		
		//s7: close connection
		em.close();
		sc.close();
		
	}
}
