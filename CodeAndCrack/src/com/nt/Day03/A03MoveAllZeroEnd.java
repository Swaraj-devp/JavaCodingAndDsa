package com.nt.Day03;

import java.util.Arrays;

public class A03MoveAllZeroEnd {

	public static void main(String[] args) {
		
		int [] arr = {0,1,2,3,0,4,0};
		
		int index=0;
		
		for(int i=0; i<arr.length;i++) {
			
			if(arr[i]!=0) {
				
				arr[index]=arr[i];
				index++;
			}
		}
		 // Fill remaining positions with zeros
        while (index < arr.length) {
            arr[index] = 0;
            index++;
        }
		
		System.out.println(Arrays.toString(arr));
	}
}
