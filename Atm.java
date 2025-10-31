/*
 * to dispatch the currency based on the given condition from the ATM
 */
package com.Selfappln;
import java.util.*;

public class Atm {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter the amount: ");
		int amount=scan.nextInt();
		int note2=0,note5=0;
		if(amount<=0) {
			System.out.println("Enter correct amount.");
		}
		else if(amount%500!=0) {
			System.out.println("please enter the amount multiple of 500 ");
		}
		else {
			if(amount==500) {
				System.out.println("5 notes of 100");
			}
			else {
				amount-=500;
				if(amount>2000) {
					note2=amount/2000;
					amount%=2000;
				}
				if(amount<=2000) {
					note5=amount/500;
				}
				System.out.print("5 notes of 100, ");
				if(note5>0) {
					System.out.print(note5+" notes of 500 ");
				}
				if(note2>0) {
					System.out.print(","+note2+" notes of 2000.");
				}
			}
		}
		scan.close();
	}
}
