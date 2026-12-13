package com.nt.Day01;

public class A01ReverseString {

	public static void main(String[] args) {

		String name = "Swaraj  Ghadage";

		char[] arr = name.toCharArray();

		int left = 0;

		int right = name.length() - 1;

		while (left < right) {

			char temp = arr[left];

			arr[left] = arr[right];

			arr[right] = temp;

			left++;
			right--;

		}
		System.out.println(new String(arr));

	}
}
