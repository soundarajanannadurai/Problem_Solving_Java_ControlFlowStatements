/*
 * Convert the given word depends on the condition
 */
package com.HandsOnappln;
import java.util.*;
public class WordConversion {
	public static void main(String[] args) {
		System.out.println("Enter three words: ");
		Scanner f1=new Scanner(System.in);
		String first=f1.next();
		String second=f1.next();
		String third=f1.next();
		first=first.toLowerCase();
		second=second.toLowerCase();
		third=third.toLowerCase();
		first=first.replaceAll("[aeiou]","%");
		second=second.replaceAll("[qwrtypsdfghjklzxcvbnm]","#" );
		System.out.println(first+second+third);
		f1.close();
	}	
}
