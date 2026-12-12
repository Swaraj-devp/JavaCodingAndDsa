package com.nt.Day01;

public class A04FindSecondSmallest {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 4, 5, 6 };

		int smallest = Integer.MAX_VALUE;
		int secondSmallest = Integer.MAX_VALUE;

		for (int num : arr) {

			if (num < smallest) {

				secondSmallest = smallest;
				smallest = num;

			} else if (secondSmallest > num && smallest < num) {
				secondSmallest = num;
			}
		}

		System.out.println("Second Smallest Number : " + secondSmallest);


	}
}
