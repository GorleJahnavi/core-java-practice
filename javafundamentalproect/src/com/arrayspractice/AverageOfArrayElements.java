package com.arrayspractice;

public class AverageOfArrayElements {

	public static void main(String[] args) {
		
		int[] arr = {15,20,35,40,55,60,75};
		int sum = 0;
		for(int num : arr) {
			sum += num;
		}
		
		double avg = (double)sum/arr.length;
		
		System.out.println("Average : " + avg);
	}

}
