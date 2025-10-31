/*
 * To supply the order depends on credit status and stock available.
 */
package com.Selfappln;
import java.util.*;

public class Stock {
	public static void main(String[] args) {
		System.out.println("Enter the Stock,ordered and "
				+ "credit status(Y or N)");
		Scanner scan=new Scanner(System.in);
		int stock=scan.nextInt();
		int order=scan.nextInt();
		char credit=scan.next().charAt(0);
		if(credit=='Y') {
			System.out.println("Cannot supply");
		}
		else {
			if(stock<order) {
				System.out.println(stock+" Supplied.Out of stock. "
						+ "Balance will be refunded.");
			}
			else {
				System.out.println(order+" Supplied");
			}
		}
		scan.close();
	}
}
