package com.nt.Day03;

public class A04MaxAndMin {

	public static void main(String[] args) {
		
		int[] arr = {45, 12, 89, 3, 67, 23};
		
		int max = arr[0];
		int min = arr[0];
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>max) {
				max = arr[i];
				
			}else if(arr[i]<min) {
				min =arr[i];
			}
		}
		System.out.println(max +" , "+min);
	}
}
