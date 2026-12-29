package com.javaintroduction;

interface In1{
	public abstract void hello();
}
class TestIn1 implements In1{

	@Override
	public void hello() {
		System.out.println("hello guys mock up inteviews are game changers");
		
	}
	
}
public class LambdaExpress {

	public static void main(String[] args) {
		In1 i = new TestIn1();
		i.hello();
		 

	}

}
