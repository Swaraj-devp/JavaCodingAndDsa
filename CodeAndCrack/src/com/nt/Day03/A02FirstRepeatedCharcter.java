package com.nt.Day03;

import java.util.HashSet;

public class A02FirstRepeatedCharcter {

	public static void main(String[] args) {

		String str = "Swiss";

		HashSet<Character> set = new HashSet<Character>();

		for (int i = 0; i < str.length(); i++) {

			char ch = str.charAt(i);

			if (!set.add(ch)) {
				System.out.println("First Repeated Character: " + ch);
				break;
			}
		}
	}
}
