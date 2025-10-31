/*
 * to check the entered answer is correct or not.
 */
package com.Selfappln;
import java.util.*;

public class Currency {
	public static void main(String[] args) {
		System.out.println("Enter currency of India");
		Scanner scan=new Scanner(System.in);
		int count=0;
		for(int i=0;i<3;i++) {
			String str=scan.next();
			if(str.equalsIgnoreCase("rupee")) {
				System.out.println("Answer is correct");
				break;
			}
			else {
				count++;
				if(count==3) {
					System.out.println("Sorry it is Rupee");
					break;
				}
				else {
					System.out.println("Try Again");
				}
			}
		}
		scan.close();
	}
}
