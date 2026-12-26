package com.arrayspractice;

public class MaximumArrayElement {

	public static void main(String[] args) {
		
		int[] marks = {11,22,99,77,1,63,186};
		int max = marks[0];
		
		for(int i=0; i<marks.length; i++) {
			
			if(marks[i] > max) {
				max = marks[i];
			}
		
		}
		System.out.println("Maximum marks : " + max);
	}

}
