/*
 * to find whether the number is divisible by 5 or not
 */
package com.Selfappln;
import java.util.*;

public class Group {
	public static void main(String[] args) {
		int ticket;
		System.out.println("Enter ticket:");
		Scanner scan=new Scanner(System.in);
		ticket=scan.nextInt();
		if(ticket%10==0) {
			System.out.println("Group Leader");
		}
		else {
			System.out.println("Group Member");
		}
		scan.close();
	}
}
