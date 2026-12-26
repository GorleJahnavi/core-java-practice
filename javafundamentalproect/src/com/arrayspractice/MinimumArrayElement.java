package com.arrayspractice;

public class MinimumArrayElement {

	public static void main(String[] args) {
		
		int[] marks = {82,29,48,94,72,92,100};
		int min = marks[0];
		
		for(int i=0; i < marks.length; i++) {
			
			if(min > marks[i]) {
				min = marks[i];
			}
		
		}
		System.out.println("Minimun marks : " + min);
	}

}
