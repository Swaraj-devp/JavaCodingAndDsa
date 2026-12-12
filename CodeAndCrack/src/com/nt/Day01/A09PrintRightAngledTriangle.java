package com.nt.Day01;

public class A09PrintRightAngledTriangle {

	public static void main(String[] args) {

		int num = 5;

		for (int i = 0; i <= num; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print("*");
			}
			System.out.println();
		}
		
	}
}
