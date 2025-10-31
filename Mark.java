/*
 * to check the entered mark is correct or not
 */
package com.HandsOnappln;
import java.util.*;
public class Mark {
	public static void main(String[] args) {
		System.out.println("Enter a mark:");
		Scanner scan=new Scanner(System.in);
		int mark=scan.nextInt();
		if(mark<0 || mark>100) {
			System.out.println("Invalid Entry");
		}
		else {
			System.out.println("Valid entry");
		}
		scan.close();
	}
}
