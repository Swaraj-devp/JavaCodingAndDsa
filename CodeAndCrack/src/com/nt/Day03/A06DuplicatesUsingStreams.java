package com.nt.Day03;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class A06DuplicatesUsingStreams {

	public static void main(String[] args) {
		List<Integer> numbers =
			    Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6, 3);
		
//		Set<Integer> seen = new HashSet<Integer>();
//		
//		Set<Integer> duplicates = numbers.stream()
//				.filter(num->!seen.add(num))
//				.collect(Collectors.toSet());
				
				
				Map<Integer, Long> duplicates = numbers.stream()
				        .collect(Collectors.groupingBy(
				                Function.identity(),
				                Collectors.counting()
				        ))
				        .entrySet()
				        .stream()
				        .filter(entry -> entry.getValue() > 1)
				        .collect(Collectors.toMap(
				                Map.Entry::getKey,
				                Map.Entry::getValue
				        ));

				System.out.println(duplicates);
	}
}
