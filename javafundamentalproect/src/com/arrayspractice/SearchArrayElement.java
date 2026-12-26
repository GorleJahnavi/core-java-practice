package com.arrayspractice;

public class SearchArrayElement {

	public static void main(String[] args) {
		
		int[] numbers = {10,20,30,40,50,60,70};
		int num = 50;
		
		for(int i=0; i<numbers.length; i++) {
			if(num == numbers[i]) {
				System.out.println(numbers[i] + " is found at "+ i +" Index!");
			}
		}
	
	}

}
