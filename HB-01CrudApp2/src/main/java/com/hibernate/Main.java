package com.hibernate;

import java.io.IOException;
import java.util.Scanner;

import com.hibernate.service.CrudOperation;
import com.hibernate.utility.Hibernateutil;

public class Main {

	public static void main(String[] args) throws IOException {

		Scanner sc = new Scanner(System.in);

		System.out.println("Crud Operation Perform");
		System.out.println("1. Insert");
		System.out.println("2. Get");
		System.out.println("3. Merge");
		System.out.println("4. Remove");

		System.out.println("enter operation number :: ");

		int num = sc.nextInt();

		switch (num) {
		case 1:
			CrudOperation.persist();
			break;
		case 2:
			CrudOperation.get();
			break;
		case 3:
			CrudOperation.merge();
			break;
		case 4:
			CrudOperation.remove();
			break;
		default:
			System.out.println("wrong number enter, try again");

		}

		Hibernateutil.closeSessionFactory();

	}

}
