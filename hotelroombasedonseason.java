package com.codegnan.assignmentday9;

import java.util.Scanner;

public class hotelroombasedonseason {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the room ");
		int room=sc.nextInt();
		System.out.println("Enter the season ");
		int season=sc.nextInt();
		switch(room) {
		case 1:
			if(season==1) {
				System.out.println("$100");
			}
			else {
				if(season==2) {
					System.out.println("$80");
				}
				else {
					System.out.println("Invalid Input");
				}
			}
			break;
		case 2:
			if(season==1) {
				System.out.println("$200");
			}
			else {
				if(season==2) {
					System.out.println("$150");
				}
				else {
					System.out.println("Invalid Input");
				}
			}
			break;
		default:
			System.out.println("Invalid Input");
			
		
		}
		
	}
}
