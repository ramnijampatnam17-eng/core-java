package com.javaintroduction;

interface In1{
	public abstract void hello();
}
public class Testjava8demo1 {

	public static void main(String[] args) {
		In1 i = () -> 
			System.out.println("hello guys mock up inteviews are game changers....");
			
		i.hello();

	}

}
