package com.studentApp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	
	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

	Student(String name, int age, String studentId){
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)) {
		this.name=name;
		this.age=age;
		this.studentId= studentId;
		courses= new ArrayList<String>();
		}
	}
	
	
	private boolean validateStudentId(String studentId) {
		String studentIdRegex="S-[0-9]+$"; //"S-\\d+$"
		Pattern studentIdPattern=Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher= studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid student id .... Use format Eg.  S-123");
			return false;
		}
		
	}


	void enrollCourse(String course) {
		if(validateCourse(course)) {
		if(!courses.contains(course) && validateCourse(course)) {
			courses.add(course);
		System.out.println("Student is enrolled to "+course+ " successfully.");
		}else {
			System.err.println("Student is already enrolled to "+ course);
		}
		}
	}
	
	void printStudentInfo() {
		System.out.println("========= Student information =========");
		System.out.println("student name: "+name);
		System.out.println("student age: "+age);
		System.out.println("student id: "+studentId);
		System.out.println("Enrolled for: "+courses);
	}
	
	public boolean validateAge(int age) {
		if(age >=19 && age <= 35) {
			return true;
		}else {
			System.err.println("Invalid age!!! Student age needs to be between 19 and 35");
			return false;
		}
	}
	
	public boolean validateName(String name) {
		String nameRegex="^[a-zA-z\\s]+$";
		Pattern namePattern=Pattern.compile(nameRegex);
		Matcher nameMatcher=namePattern.matcher(name);
		
		if(nameMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid name!!! Please enter alphabates only");
			return false;
		}
	}
	
	public boolean validateCourse(String course) {
		if(course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;
		}else {
			System.err.println("Invalid course name!!! Please enter couses from list [Java,DSA,Devops]");
			return false;
		}
	}
	
    @Override
    public String toString() {
        return "Student{name='" + name + "', age=" + age + ", studentId='" + studentId + "'}";
    }
	


}
