package com.controller;

import java.util.Scanner;

import com.service.ServiceCms;
import com.service.Servicecmsimpl;

public class CMSController {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		ServiceCms s = new Servicecmsimpl();
		
		boolean flag  = true;
		while(flag) {
			System.out.println("1.Add Course");
			System.out.println("2.Display Course");
			System.out.println("3.Add Faculty");
			System.out.println("4.Display Faculty");
			System.out.println("5.Add Batch");
			System.out.println("6.Display Batch");
			System.out.println("7.Add Student");
			System.out.println("8.Display Student");
			System.out.println("9.Update Functions");
			System.out.println("10.Delete Functions");
			System.out.println("Enter your choice");
			int ch = sc.nextInt();
			
			switch(ch){
			case 1:
				s.addCourse();
				break;
			case 2:
				s.displayCourse();
				break;
			case 3:
				s.addFaculty();
				break;
			case 4:
				s.displayFaculty();
				break;
			case 5:
				s.addBatch();
				break;
			case 6:
				s.DisplayBatch();
				break;
			case 7:
				s.addStudent();
				break;
			case 8:
				s.displayStudent();
				break;
			case 9:
				s.updateFunctions();
				break;
			case 10:
				s.deleteFunctions();
				break;
			case 11:
				flag = false;
				break;
			default:
				System.out.println("Invalid choice");
			}
			
		}
		
	}
}
