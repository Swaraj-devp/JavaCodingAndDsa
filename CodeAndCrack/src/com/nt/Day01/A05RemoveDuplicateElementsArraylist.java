package com.nt.Day01;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;

public class A05RemoveDuplicateElementsArraylist {

	public static void main(String[] args) {
		
		ArrayList<Integer> list = new ArrayList<>(
			    Arrays.asList(10, 20, 10, 30, 20, 40, 50)
			);
		
		LinkedHashSet<Integer> set = new LinkedHashSet<Integer>();
		set.addAll(list);
		
		
		ArrayList<Integer> removeDuplicate = new ArrayList<>(set);
		
		for(int num :removeDuplicate) {
			System.out.print(num+", ");
		}
	}
}
