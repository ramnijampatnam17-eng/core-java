package com.javaintroduction;

interface In2{
	int sqrt(int i);
}
public class Testjava8demo2 {
	public static void main(String[] args) {
		In2 i = (a)->a*a;
		System.out.println(i.sqrt(10));
		
	}

}
