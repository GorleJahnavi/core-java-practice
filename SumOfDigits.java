package com.javaintroduction;

import java.util.Scanner;

public class SumOfDigits {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a Number : ");
		int num = sc.nextInt();
		int temp = num;
		
		int lastDigit = temp % 10;
		System.out.println("Last Digit : "+lastDigit);
		
		while(temp>=10) {
			temp = temp / 10;
		}
		int firstDigit = temp;
		System.out.println("First Digt : "+ firstDigit);
		
		int sum = firstDigit + lastDigit;
		System.out.println("Sum of First digit and Last Digit : " + sum);
		sc.close();
	}

}
