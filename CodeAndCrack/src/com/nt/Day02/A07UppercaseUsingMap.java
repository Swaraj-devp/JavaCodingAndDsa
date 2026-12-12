package com.nt.Day02;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class A07UppercaseUsingMap {

	public static void main(String[] args) {
		
		List<String> names = Arrays.asList("swaraj", "java", "spring", "hibernate");
		
		List<String> Uppercase = names.stream()
				.map(String::toUpperCase)
				.collect(Collectors.toList());
		System.out.println(Uppercase);
	}
}
