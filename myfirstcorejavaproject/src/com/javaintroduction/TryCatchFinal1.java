package com.javaintroduction;

public class TryCatchFinal1 {

	public static void main(String[] args) {
		System.out.println("main method started!!!");
		try {
			System.out.println("in try");
			System.exit(0);
			System.out.println(10/0);
		}catch(Exception e) {
			System.err.println("in catch");
			System.err.println(e.getMessage());
		}
		finally {
			System.out.println("in final");
		}
		
		}

	}


