package com.javaintroduction;

import java.sql.Date;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class Student{
	String name;
	double marks;
	public Student(String name, double marks) {
		super();
		this.name = name;
		this.marks = marks;
	}
	
}
public class Testjava8POC1 {

	public static void main(String[] args) {
		Student s1 = new Student("sai",95);
		Student s2 = new Student("bala",85);
		Student s3 = new Student("ram",75);
		Student s4 = new Student("prash",65);
		Student s5 = new Student("yash",55);
		
		Function<Student,String> f1 = (st) ->{
			String grade = "";
			if(st.marks>=90) {
				grade = "A";	
			}else if(st.marks>=80) {
				grade = "B";
			}else if(st.marks>=70) {
				grade = "C";
			}else if(st.marks>=60) {
				grade = "D";
			}else if(st.marks>=50) {
				grade = "E";
			}else {
				grade = "F";
			}
			return grade;
		};
		Predicate<Student> p1 = (st)->st.marks>=80;
		
		Consumer<Student> c1 = (s)->{
			System.out.println(s.name);
			System.out.println(s.marks);
			System.out.println(f1.apply(s));
			System.out.println("****************");
			
		};
		Supplier<Date> sp = ()->{
			return new Date(0);
			
		};
		
		Student[] students = {s1,s2,s3,s4,s5};
		for(Student s:students) {
			if(p1.test(s)) {
				c1.accept(s);
				sp.get();
				
			}

		}
	}


}
