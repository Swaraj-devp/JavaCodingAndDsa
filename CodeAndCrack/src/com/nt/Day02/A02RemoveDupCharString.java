package com.nt.Day02;

import java.util.LinkedHashSet;
import java.util.Set;

public class A02RemoveDupCharString {

	public static void main(String[] args) {

		String str = "Swaraj";

		Set<Character> set = new LinkedHashSet<>();

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			set.add(ch);
		}
		System.out.println(set);
	}
}
