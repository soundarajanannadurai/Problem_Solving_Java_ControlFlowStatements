/*
 * to bonus of a employee from salaryof 5%
 */
package com.Selfappln;
import java.util.*;

public class Bonus {
	public static void main(String[] args) {
		int salary,year,bonus;
		System.out.println("Enter salary experience:");
		Scanner scan=new Scanner(System.in);
		salary=scan.nextInt();
		year=scan.nextInt();
		if(year>5) {
			bonus=salary*5/100;
			System.out.println(bonus);
		}
		else {
			System.out.println("0");
		}
		scan.close();
	}
}
