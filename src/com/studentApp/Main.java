package com.studentApp;

public class Main {

	public static void main(String[] args) {
		System.out.println("********************* Student Management System ***************************");
		System.out.println("***************** Welcome ********************************");
		
		Student s1; 
		s1= new Student("kapil", 22, "S-2");
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("Devops");
		s1.enrollCourse("arts");
		s1.printStudentInfo();
		
		Student s2= new Student("Dada", 23, "S-22");
		s2.enrollCourse("Java");
		s2.printStudentInfo();
		
		
		Student s3= new Student("Dgadu", 21, "S-27");
		s3.enrollCourse("Devops");
		s3.printStudentInfo();

	}

}
