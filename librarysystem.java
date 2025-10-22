package com.codegnan.assignmentday9;

import java.util.Scanner;

public class librarysystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the Book Code");
		int code=sc.nextInt();	
		System.out.println("Enter the days");
		int day=sc.nextInt();
		int total;
		switch(code) {
		case 1:
			if(day>=1 && day<=5) {
				total=day*1;
				System.out.println("The total Cost is :"+total);
			}
			break;
		case 2:
			if(day>5 && day<=10) {
				total=day*2;
				System.out.println("The total Cost is :"+total);
			}
			break;
		case 3:
			if(day>10) {
				total=day*5;
				System.out.println("The total Cost is :"+total);
			}
			break;
		
		default:
			System.out.println("Invalid Code");
		
		}
		
	}

}
