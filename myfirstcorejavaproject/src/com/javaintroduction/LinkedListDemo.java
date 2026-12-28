package com.javaintroduction;

import java.util.ArrayList;
import java.util.List;

public class LinkedListDemo {

	public static void main(String[] args) {
		List<Integer> sl=new ArrayList<>();
		sl.add(1);
		sl.add(3);
		sl.add(4);
		sl.add(5);
		sl.add(6);
		sl.add(1,2);
		sl.set(3,30);
		System.out.println(sl);
		System.out.println(sl.size());
	}

}
