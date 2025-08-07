package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {
	
		public static List<Student> studentList;

	public static void main(String[] args) {
		System.out.println("********************* Student Management System ***************************");
		System.out.println("***************** Welcome ********************************");
		
		studentList= new ArrayList<Student>();
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter student name ");
		String name=sc.next();
		
		System.out.println("Enter student age ");
		int age= sc.nextInt();
		
//		Student s1; 
//		s1= new Student("kapil", 22, "S-2");
//		s1.enrollCourse("Java");
//		
//		Student s2= new Student("Dada", 23, "S-22");
//		s2.enrollCourse("DSA");
//
//		
//		
//		Student s3= new Student("Dgadu", 21, "S-27");
//		s3.enrollCourse("Devops");
////		s3.printStudentInfo();
//
//		studentList= new ArrayList<Student>();
//		studentList.add(s1);
//		studentList.add(s2);
//		studentList.add(s3);
//	//	System.out.println(studentList);
//		Student result= findStudentById("S-27");
//		System.out.println("result"+ result);
//		sortByName();
	}	
		private static void sortByName() {
		Comparator<Student> studentNameComparator= (o1,o2) -> o1.getName().compareTo(o2.getName());

//			new Comparator<Student>() {
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//				return o1.getName().compareTo(o2.getName());
//			}
//		};
			
		Collections.sort(studentList, studentNameComparator);
		System.out.println(studentList);
		
		
	}
		public static Student findStudentById(String studentId) {
			
			Student result=null;
		
		try {
				 result= studentList
						.stream()
						.filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
						.findFirst()
						.orElseThrow(() -> new RuntimeException("No Data found!!!"));
				
		}catch(RuntimeException e) {
			System.out.println("Student with ID " +studentId+ " not found!!");
		}
		return result;
		
		}
		
		


}
