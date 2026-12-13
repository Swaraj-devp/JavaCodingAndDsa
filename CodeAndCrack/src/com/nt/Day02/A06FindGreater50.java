package com.nt.Day02;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A06FindGreater50 {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(10, 60, 45, 80, 30, 90, 55);
		
		List<Integer> greater = numbers.stream()
				.filter(n->n>50).collect(Collectors.toList());
		
		System.out.println(greater);
	}
}
