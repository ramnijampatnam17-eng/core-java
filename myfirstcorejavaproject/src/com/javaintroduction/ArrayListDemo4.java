package com.javaintroduction;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class ArrayListDemo4 {

	public static void main(String[] args) {
		List<String> rm=new ArrayList<>();
		rm.add("rohit");
		rm.add("dhoni");
		rm.add("virat");
		rm.add("gill");
		rm.add("abhishek sharma");
		rm.add("head");
		rm.add("sachin");
		rm.add("hardik");

		ListIterator<String> itr=rm.listIterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		System.out.println(">>>>>>>>>>");

		while(itr.hasPrevious()) {
			System.out.println(itr.previous());
		}
		

	}

}
