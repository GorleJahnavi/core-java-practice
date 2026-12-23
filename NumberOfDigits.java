package com.javaintroduction;

import java.util.Scanner;

public class NumberOfDigits {

	public static void main(String[] args) {
<<<<<<< HEAD
		Scanner sc = new Scanner(System.in);
=======
		Scanner sc = new Scanner(System.in)
>>>>>>> branch 'main' of https://github.com/GorleJahnavi/core-java-practice
			System.out.println("Enter a Number : ");
			int num = sc.nextInt();
			
			int count = 0;
			while(num>0) {
				num = num / 10;
				count++;
			}
			System.out.println("Number of Digits : " + count);
			sc.close();
	}

}
