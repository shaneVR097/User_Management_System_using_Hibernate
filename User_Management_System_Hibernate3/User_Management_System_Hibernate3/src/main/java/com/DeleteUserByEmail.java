package com;

import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class DeleteUserByEmail {
	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		String remv = "DELETE from UserInformation user where user.eml=?1";
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query q= em.createQuery(remv);
		System.out.println("Enter Email to find and remove user: ");
		q.setParameter(1, sc.next());
		int res= q.executeUpdate();
		System.out.println("Data Deletion "+((res!=0)?"Successful":"Failed")+" !!");
		et.commit();
		em.close();
		sc.close();
	}
}
