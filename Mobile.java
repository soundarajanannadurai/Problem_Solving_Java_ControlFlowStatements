/*
 * To find the mobile is choosen withen the budget or not
 * @author
 */

package com.HandsOnappln;
import java.util.*;
public class Mobile {
	public static void main(String[] args) {
		System.out.println("Enter the cost");
		Scanner scan=new Scanner(System.in);
		int cost=scan.nextInt();
		if(cost<=15000) {
			System.out.println("Mobile chosen is within the budget");
		}
		else {
			System.out.println("Mobile chosen is beyound the budget");
		}
		scan.close();
	}

}
