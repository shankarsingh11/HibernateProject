package com.hibernate;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.criteria.HibernateCriteriaBuilder;
import org.hibernate.Filter;

import com.hibernate.entity.BankAccount;
import com.hibernate.utility.Hibernateutil;

import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

public class SelectAppUsingCriterianAPI {

	public static void main(String[] args) {
		Session session = null;

		try {

			session = Hibernateutil.getSession();
            
			// Create Filter object
			Filter filter = session.enableFilter("FILTER_BANK_ACCOUNT_STATUS");
			// Set Filter Parameter
			filter.setParameter("accType1", "blocked");
			filter.setParameter("accType2", "closed");

			
			//Create CriteriaBuilder
            HibernateCriteriaBuilder cb = session.getCriteriaBuilder();

            //Create CriteriaQuery for BankAccount
            CriteriaQuery<BankAccount> cq = cb.createQuery(BankAccount.class);
            Root<BankAccount> root = cq.from(BankAccount.class);

            //Add condition using Criteria API
            cq.select(root).where(cb.ge(root.get("balance"), 10000));

            //Execute Query (Filter Enabled)
            List<BankAccount> filteredList = session.createQuery(cq).getResultList();

            System.out.println("Accounts WITH Filter (excluding blocked/closed)");
            filteredList.forEach(System.out::println);

            //Disable Filter
            session.disableFilter("FILTER_BANK_ACCOUNT_STATUS");

            //Execute SAME Criteria Query again (Filter Disabled)
            
          //Create CriteriaQuery for BankAccount
            CriteriaQuery<BankAccount> cq2 = cb.createQuery(BankAccount.class);
            Root<BankAccount> root2 = cq.from(BankAccount.class);

            //Add condition using Criteria API
            cq2.select(root2).where(cb.ge(root2.get("balance"), 10000));
            
            List<BankAccount> allAccounts = session.createQuery(cq).getResultList();
            System.out.println("Accounts WITHOUT Filter (all accounts)");
            allAccounts.forEach(System.out::println);
			
			

		} catch (HibernateException he) {

			he.printStackTrace();

		} finally {

			Hibernateutil.closeSession(session);
			Hibernateutil.closeSessionFactory();
		}

	}

}
