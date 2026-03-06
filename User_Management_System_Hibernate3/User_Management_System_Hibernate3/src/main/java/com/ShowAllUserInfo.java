package com;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

public class ShowAllUserInfo {
	public static void main(String[] args) {
		String show = "SELECT user from UserInformation user";
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("User_Management_System_Hibernate3");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		Query q = em.createQuery(show);
		List<UserInformation> users = q.getResultList();
		for(UserInformation x:users) {
			System.out.println(x.printDetails());
			System.out.println("------------------------------------------------------------------------------");
		}
		em.close();
	}
}
