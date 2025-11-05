package com.hibernate;

import com.hibernate.dao.InsurancePolicyDao;
import com.hibernate.dao.InsurancePolicyDaoImpl;

public class InsertApp {

	public static void main(String[] args) {
		
		InsurancePolicyDao daoImpl = new InsurancePolicyDaoImpl();
		
		String result = daoImpl.transferPolicies(12);
        System.out.println(result);   
		
	}

}
