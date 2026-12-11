package classandobject;

import java.util.Scanner;

public class Student {
	String name;
	int age;
	
	void acceptStudentData() {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Student name:- ");
		name = sc.next();
		
		System.out.println("Enter Student Age:- ");
		age = sc.nextInt();
	}
	
	void showStudentData() {
		
		System.out.println("Enter Student name:- "+name);
		
		System.out.println("Enter Student Age:- "+age);
	}
}
