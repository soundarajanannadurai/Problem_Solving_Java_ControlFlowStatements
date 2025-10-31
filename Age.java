/*
 * Print the location based on given constraints
 */
package com.Selfappln;
import java.util.*;

public class Age {
	public static void main(String[] args) {
		System.out.println("Enter age and Gender(M,F)");
		Scanner scan=new Scanner(System.in);
		int age= scan.nextInt();
		char gender=scan.next().charAt(0);
		if(gender=='F') {
			System.out.println("Urban Area");
		}
		else {
			if(age>20 && age<40) {
				System.out.println("Anywhere");
			}
			else if(age>40 && age<60) {
				System.out.println("Urban Area");
			}
			else {
				System.out.println("ERROR");
			}
		}
		scan.close();
	}
}
