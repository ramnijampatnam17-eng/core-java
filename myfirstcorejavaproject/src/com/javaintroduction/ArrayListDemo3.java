package com.javaintroduction;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ArrayListDemo3 {

	public static void main(String[] args) {
		List<Integer> al=new ArrayList<>();
		al.add(60);
		al.add(61);
		al.add(62);
		al.add(63);
		al.add(64);
		al.add(65);
		Iterator<Integer> itr=al.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println(al);
		System.out.println(al.size());
		

	}

}
