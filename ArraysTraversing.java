package com.javaintroduction;

public class ArraysTraversing {

	public static void main(String[] args) throws InterruptedException {
		
		int[] arr= {10,20,30,40,50};
		
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
			Thread.sleep(1000);
		}
	}

}
