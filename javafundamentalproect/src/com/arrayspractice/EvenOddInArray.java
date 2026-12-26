package com.arrayspractice;

public class EvenOddInArray {

	public static void main(String[] args) {
		
		int[] numbers = {12,23,34,56,45,67,89,78,90};
		int even_count = 0;
		int odd_count = 0;
		
		for(int i=0;i<numbers.length;i++) {
		
			if(numbers[i] != 0) {
			
				if(numbers[i] % 2 == 0) {
				
					System.out.println("Even numbers : " + numbers[i]);
					even_count++;
				
				}else {
				
					System.out.println("Odd numbers : " + numbers[i]);
					odd_count++;
				
				}
			
			}
		
		}
		
		System.out.println("Number of Even Numbers in Array : " + even_count);
		System.out.println("Number of Odd Numbers in Array : " + odd_count);
	
	}

}
