package com.studentApp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

	public static List<Student> studentList;
	public static Scanner sc;

	public static void main(String[] args) {
		System.out.println("********************* Student Management System ***************************");

		studentList = new ArrayList<Student>();
		while (true) {
			System.out.println("***************** Welcome ********************************");
			System.out.println("1. Register student");
			System.out.println("2. Find student with studentId");
			System.out.println("3. List All student information");
			System.out.println("4. List student information in sorted order");
			System.out.println("5. Exit");
			sc = new Scanner(System.in);
			int option = sc.nextInt();

			switch (option) {
			case 1:
				enrollStudent(sc);
				break;
			case 2:
				findStudentById(sc);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				exit();
				break;
			default:
				System.out.println("invalid option selected!.. Enter between 1 to 5");
			}
		}
	}

	private static void findStudentById(Scanner sc2) {
		Student studentFound = null;
		System.out.println("Enter the student id..");
		String studentId= sc2.next();
		try {
			studentFound = studentList.stream().filter(student -> student.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!!"));

		} catch (RuntimeException e) {
			System.out.println("Student with ID " + studentId + " not found!!");
		}
		studentFound.printStudentInfo();;
	}

	

	private static void exit() {
		System.out.println("Good Bye!!!");
		System.exit(0);

	}

	private static void printAllStudentData() {
		if(studentList.size()>0) {
		System.out.println("-------------------- PRINT ALL STUDENT DATA -------------------------");
		for (Student student : studentList) {
			student.printStudentInfo();
			System.out.println("------------***********------------");
		}
		}else {
			System.err.println("Student List is empty!!! No record found");
		}

	}

	private static void enrollStudent(Scanner sc2) {

		System.out.println("Enter student name:");
		String studentName = sc.next();

		System.out.println("Enter student age:");
		int studentAge = sc.nextInt();

		System.out.println("Enter student id");
		String studentId = sc.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		studentList.add(newStudent);

		while (true) {
			System.out.println("Enter course name to be enrolled!!!..... type done to exit");
			String courseName = sc.next();
			if (courseName.equalsIgnoreCase("done")) {
				break;
			}
			newStudent.enrollCourse(courseName);
		}

		newStudent.printStudentInfo();

	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());

//			new Comparator<Student>() {
//			@Override
//			public int compare(Student o1, Student o2) {
//				// TODO Auto-generated method stub
//				return o1.getName().compareTo(o2.getName());
//			}
//		};

		Collections.sort(studentList, studentNameComparator);
		printAllStudentData();

	}

	public static Student findStudentById(String studentId) {

		Student result = null;

		try {
			result = studentList.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("No Data found!!!"));

		} catch (RuntimeException e) {
			System.out.println("Student with ID " + studentId + " not found!!");
		}
		return result;

	}

}
