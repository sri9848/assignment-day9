package com.codegnan.assignmentday9;

import java.util.Scanner;

public class regionbasedtax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);	
		System.out.println("Enter the region");
		int region =sc.nextInt();
		System.out.println("Enter the salary");
		int salary=sc.nextInt();
		double total;
		switch(region) {
		case 1:
			total=salary*0.05;
			System.out.println("the tax north region has :"+total);
			break;
		case 2:
			total=salary*0.06;
			System.out.println("the tax south region has :"+total);
			break;
		case 3:
			total=salary*0.07;
			System.out.println("the tax of east region has : "+total);
			break;
		case 4:
			total=salary*0.08;
			System.out.println("the tax of west region has : "+total);
			break;
		default:
			System.out.println("Invalid Region");
		}
		
	}

}
