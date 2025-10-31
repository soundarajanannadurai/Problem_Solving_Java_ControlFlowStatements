/*
 * To find sum of factorial of digits is equal to a number or not
 */
package com.HandsOnappln;
import java.util.*;

public class StrongNumber {
	public static int fact(int a) {
		if(a==1 || a==0) {
			return 1;
		}
		return a*fact(a-1);
	}
	public static void main(String[] args) {
		System.out.println("Enter a number:");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int sum=0,b,c=num;
		while(num>0) {
			b=num%10;
			sum+=fact(b);
			num=num/10;
		}
		if(c==sum) {
			System.out.println("Strong number");
		}
		else {
			System.out.println("Not a Strong number");
		}
		scan.close();
	}
}
