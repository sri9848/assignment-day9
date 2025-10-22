package com.codegnan.assignmentday9;

import java.util.Scanner;

public class weathersystemaleart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the whether");
		int whether=sc.nextInt();
		System.out.println("Enter the temparature :");
		int temp=sc.nextInt();
		switch(whether) {
		case 1:
			if(temp>=20) {
				System.out.println("Sunny");
			}
			else {
				System.out.println("Invalid Condition");
			}
			break;
		case 2:
			if(temp<20) {
				System.out.println("Rainy");
			}
			else {
				System.out.println("Invalid Condition");
			}
			break;
		case 3:
			if(temp<10) {
				System.out.println("Severe Warning");
			}
			else {
				System.out.println("Stormy");
			}
			break;
		default:
			System.out.println("Invalid Condition");
		}
	}

}
