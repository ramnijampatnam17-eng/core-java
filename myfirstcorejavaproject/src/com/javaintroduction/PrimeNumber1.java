package com.javaintroduction;

public class PrimeNumber1 {

	public static void main(String[] args) {
		int[] arr= {1,2,3,4,5,6,7,8,9};
		for(int n:arr) {
			int count=0;
			for(int i=1;i<=n;i++) {
				if(n%i==0) {
					count++;
				}
			}
			if(count==2) {
				System.out.println(n+"");
			}
		}
	}

}
