package com.nt.Day02;

public class A08ArmStrongOrNot {

	public static void main(String[] args) {
		int num = 153;
		int sum  = 0;
		int originalNum =num;
		
		while(num!=0) {
			
			int digit = num%10;
			
			sum+=digit*digit*digit;
			num =num/10;
		}
		if(sum==originalNum) {
		System.out.println("Is ArmStrong Number");
		}else {
			System.out.println("Not An Armstrong");
		}
	}
}
