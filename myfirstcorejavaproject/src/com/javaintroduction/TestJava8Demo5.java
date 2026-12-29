package com.javaintroduction;

interface Add{
	public abstract int add(int i,int j);
}
public class TestJava8Demo5 {

	public static void main(String[] args) {
		Add a = (x,y)->x+y;
		System.out.println(a.add(10,20));

	}

}
