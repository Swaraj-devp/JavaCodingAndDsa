package com.nt.Day01;

public class A10MissingNumberFromArray {

	public static void main(String[] args) {

		int[] arr = { 1, 2, 4, 6, 7, 10 };

		int min = arr[0];
		int max = arr[arr.length - 1];

		System.out.print("Missing numbers: ");

		for (int i = min; i <= max; i++) {

			boolean found = false;

			for (int j = 0; j < arr.length; j++) {
				if (arr[j] == i) {
					found = true;
					break;
				}
			}

			if (!found) {
				System.out.print(i + " ");
			}
		}

	}
}
