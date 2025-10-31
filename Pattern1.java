/*
 * to solve the given pyramid pattern
 */
package com.HandsOnappln;
import java.util.*;
public class Pattern1 {
	public static void main(String[] args) {
		System.out.println("Enter a number:");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int i,j,k;
		for(i=1;i<=num;i++) {
			for(j=1;j<=num-i;j++) {
				System.out.print("  ");
			}
			k=i;
			for(j=1;j<=i;j++) {
				System.out.print(k+" ");
				k++;
			}
			k=k-2;
			for(j=1;j<i;j++) {
				System.out.print(k+" ");
				k--;
			}
			System.out.println();
		}
		scan.close();
	}
}
