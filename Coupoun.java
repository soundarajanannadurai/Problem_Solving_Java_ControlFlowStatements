/*
 * Calculate the discount of the book
 */
package com.Selfappln;
import java.util.*;
public class Coupoun {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.print("Enter book name: ");
		String str=scan.nextLine();
		System.out.print("Enter No.of book and price: ");
		int num=scan.nextInt();
		int rate=scan.nextInt();
		rate=rate*num;
		int discount=rate*10/100;
		if(discount<=500) {
			System.out.println("Final bill: "+(rate-500));
		}
		else {
			System.out.println("Final bill: "+(rate-discount));
		}
		scan.close();
	}
}
