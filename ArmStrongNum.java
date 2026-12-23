package com.javaintroduction;

import java.util.Scanner;

public class ArmStrongNum {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in) 
			System.out.println("Enter a number : ");
			int num = sc.nextInt();
			
			boolean isArmstrong = isArmStrong(num);
			
			if(isArmstrong) {
				System.out.println(num + " is an ArmStrong Number");
			}else {
				System.out.println(num + " is not an ArmStrong Number");
			}
			sc.close();
	}

	private static boolean isArmStrong(int num) {
		boolean status = false;
		
		int r=0;
		int temp = num;
		int num1 = num;
		int sumP = 0;
		int count =0;
		
		while(num1>0) {
			num1 = num1/10;
			count++;
		}
		
		while(num>0) {
			r = num % 10;
			num = num / 10;
			sumP = (int) (sumP + Math.pow(r, count));
		}
		
		if(sumP == temp) {
			status = true;
		}
		
		return status;
	}

}
