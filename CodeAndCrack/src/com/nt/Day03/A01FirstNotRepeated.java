package com.nt.Day03;

public class A01FirstNotRepeated {

	public static void main(String[] args) {

		String str = "swiss";

		for (int i = 0; i < str.length(); i++) {

			boolean isRepeated = false;

			for (int j = 0; j < str.length(); j++) {

				if (i != j && str.charAt(i) == str.charAt(j)) {
					isRepeated = true;
					break;
				}

			}
			if (!isRepeated) {
				System.out.println("First non-repeated character: " + str.charAt(i));
				break;
			}
		}
	}
}
