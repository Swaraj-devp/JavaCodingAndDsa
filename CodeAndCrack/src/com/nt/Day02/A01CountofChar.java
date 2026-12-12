package com.nt.Day02;

import java.util.HashMap;

public class A01CountofChar {

	public static void main(String[] args) {
		
		String name = "Swaraj";
		
		
		
		HashMap<Character,Integer> map = new HashMap<>();
		
		for(int i=0; i<name.length();i++ ) {
			
			char ch =	name.charAt(i);
		//	map.put(ch, map.getOrDefault(ch, 0) + 1);

			if(map.containsKey(ch)) {
				
				map.put(ch, map.get(ch) + 1);
			}else {
				map.put(ch, 1);
			}
		}
		System.out.println(map);
	}
}
