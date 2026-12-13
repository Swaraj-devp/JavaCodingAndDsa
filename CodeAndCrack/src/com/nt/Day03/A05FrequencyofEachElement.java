package com.nt.Day03;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class A05FrequencyofEachElement {

	public static void main(String[] args) {
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 1, 4, 2, 3);
		
		
		HashMap<Integer, Integer> map = new HashMap<>();
		
		for(Integer num :numbers) {
			  map.put(num, map.getOrDefault(num, 0) + 1);
			
		}
		System.out.println(map);
		
	}
}
