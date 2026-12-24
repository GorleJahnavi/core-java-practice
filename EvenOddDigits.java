package com.javaintroduction;

import java.util.Scanner;

public class EvenOddDigits {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter a number : ");
		int num = sc.nextInt();
		
		int even = 0;
		int odd = 0;
		
		while(num != 0) {
			
			int digit = num % 10;
			
			if( digit%2 == 0 ) {
				even++;
			}else {
				odd++;
			}
			num /= 10;
			
		}
		
		System.out.println("Even digits Count in the number : " + even);
		System.out.println("Odd digits Count in the number : " + odd);

		sc.close();
		
	}
}
