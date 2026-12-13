package com.nt.Day01;

import java.util.Arrays;
import java.util.List;

public class A07FindSumStreams {

	public static void main(String[] args) {
		List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50);

		int sum = numbers.stream().mapToInt(Integer::intValue).sum();

		System.out.println("Sum of all elements: " + sum);

	}
}
