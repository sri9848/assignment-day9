package com.codegnan.assignmentday9;

import java.util.Scanner;

public class compantaward {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Role 1 is manager and 2 is devloper 3 is intern");
		int code=sc.nextInt();
		System.out.println("Enter the salary: ");
		int salary=sc.nextInt();
		double total;
		switch(code) {
		case 1:
			total=salary*0.10;
			System.out.println("the bouns has: "+total);
			break;
		case 2:
			total=salary*0.05;
			System.out.println("the bounes has: "+total);
			break;
		case 3:
			total=500;
			System.out.println("the bounes has: "+total);
			default:
				System.out.println("Invalid Role.");
		}
	}

}
