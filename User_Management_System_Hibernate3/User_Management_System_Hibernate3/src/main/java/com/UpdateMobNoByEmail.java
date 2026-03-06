package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class UpdateMobNoByEmail {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String updt = "UPDATE UserInformation user set user.mb=?1 where user.eml=?2";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query q = em.createQuery(updt);
		System.out.println(q);
		
		System.out.println("Enter New User-Mob.no. to update:\n");
		q.setParameter(1, sc.nextLong());
		System.out.println("Enter Email to find User:\n");
		q.setParameter(2, sc.next());
		
		int res = q.executeUpdate();
		System.out.println("Data Updation " + ((res!=0) ? "Successful" : "Failed" )+ " !!");		
		et.commit();
		em.close();
		sc.close();
	}
}
