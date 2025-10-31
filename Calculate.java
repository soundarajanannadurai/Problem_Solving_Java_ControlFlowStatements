/*
 * Calculate total cost based on given condition
 */
package com.HandsOnappln;
import java.util.*;
public class Calculate {
	public static void main(String[] args) {
		System.out.println("Enter Name and No.of items");
		Scanner scan=new Scanner(System.in);
		String name=scan.next();
		int num=scan.nextInt();
		if(num<10) {
			System.out.println(name+","+(num*12));
		}
		else if(num>=10 && num<100) {
			System.out.println(name+","+(num*10));
		}
		else {
			System.out.println(name+","+(num*7));
		}
		scan.close();
	}
}
