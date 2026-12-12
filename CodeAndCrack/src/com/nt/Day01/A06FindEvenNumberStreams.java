package com.nt.Day01;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A06FindEvenNumberStreams {

	public static void main(String[] args) {

		List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30, 35, 40);

		List<Integer> even = numbers.stream().filter(num -> num % 2 == 0).collect(Collectors.toList());

		System.out.println(even);
	}
}
