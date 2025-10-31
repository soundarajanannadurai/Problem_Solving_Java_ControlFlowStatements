/*
 * to find attendence percentage based on total hours and No. of hours attended by the candidate
 */
package com.HandsOnappln;
import java.util.*;
public class Attendance {
	public static void main(String[] args) {
		System.out.println("Enter No.of classes held and attended: ");
		Scanner scan=new Scanner(System.in);
		int held=scan.nextInt();
		int attend=scan.nextInt();
		int per=(attend*100)/held;
		if(per>=75) {
			System.out.println(per+" % Allowed");
		}
		else {
			System.out.println("Medical case or not(Y or N):");
			char m=scan.next().charAt(0);
			if(m=='y' || m=='Y') {
				System.out.println(per+" % Allowed");
			}
			else {
				System.out.println(per+" % Not Allowed");
			}
		}
		scan.close();
	}
}
