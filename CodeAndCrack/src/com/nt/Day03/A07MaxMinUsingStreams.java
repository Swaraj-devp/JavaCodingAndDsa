package com.nt.Day03;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class A07MaxMinUsingStreams {

	public static void main(String[] args) {
		
		List<Integer> numbers =
			    Arrays.asList(45, 12, 89, 3, 67, 23);
		
		Optional<Integer> min = numbers.stream()
                .min(Integer::compareTo);

        Optional<Integer> max = numbers.stream()
                .max(Integer::compareTo);
        
        System.out.println("Minimum: " + min.get());
        System.out.println("Maximum: " + max.get());
        //Optional approach 
        int min1 = numbers.stream()
                .mapToInt(Integer::intValue)
                .min()
                .orElse(0);

        int max1 = numbers.stream()
                .mapToInt(Integer::intValue)
                .max()
                .orElse(0);

        System.out.println("Minimum 1: " + min1);
        System.out.println("Maximum 1: " + max1);
	}
}
