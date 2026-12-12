package com.nt.Day02;

import java.util.HashSet;

public class A04DuplicateElemetInArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 3, 2, 4, 5, 1, 6, 3 };

		HashSet<Integer> seen = new HashSet<Integer>();

		HashSet<Integer> duplicate = new HashSet<Integer>();

		for (int num : arr) {

			if (!seen.add(num)) {
				duplicate.add(num);
			}
		}
		System.out.println("Duplicate elements: " + duplicate);
	}
}
