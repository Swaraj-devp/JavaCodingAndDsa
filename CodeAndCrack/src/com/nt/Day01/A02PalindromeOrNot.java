package com.nt.Day01;

public class A02PalindromeOrNot {

	public static void main(String[] args) {
		
		String str = "SWISS";
		
		char[] ch = str.toCharArray();
		int left =0;
		int right = str.length()-1;
		
		boolean isPalindrome = true;
		while(left<right) {
			
			if(ch[left]!=ch[right]) {
				
				isPalindrome=false;
				break;
			}
			left++;
			right--;
		}
		if (isPalindrome) {
			System.out.println("String is Palindrome");
		}else {
			System.out.println("String is not palindrome");
		}
	}
}
