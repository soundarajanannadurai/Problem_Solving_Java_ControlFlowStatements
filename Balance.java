/*
 * to find the entered number is multiples of 500 or not
 */
package com.Selfappln;
import java.util.*;

public class Balance {
	public static void main(String[] args) {
		System.out.println("Enter amount");
		Scanner scan=new Scanner(System.in);
		int amount= scan.nextInt();
		if(amount>10000) {
			System.out.println("Insufficient Balance");
		}
		else if(amount<=10000) {
			if(amount%500 == 0) {
				System.out.println("Valid amount, transaction in process");
			}
			else {
				System.out.println("Please enter amount multiple of 500 ");
			}
		}
		else {
			System.out.println("Enter amount correctly");
		}
		scan.close();
	}
}
