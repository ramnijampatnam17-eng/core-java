package com.javaintroduction;

interface In5Demo3{
	public abstract int add(int i,int j);
}
class AddImpl implements In5Demo3{

	@Override
	public int add(int i, int j) {
		int sum=i+j;
		return sum;
	}
	
}

public class TestJava8Demo3 {

	public static void main(String[] args) {
		In5Demo3 i = new AddImpl();
		int sum = i.add(300,400);
		System.out.println(sum);

	}

}
