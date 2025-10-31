/*
 * to solve the given pyramid pattern
 */
package com.HandsOnappln;
import java.util.*;
public class Pattern2 {
	public static void main(String[] args) {
		System.out.println("Enter a number:");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		int i,j,k;
		for(i=0;i<num;i++) {
			for(j=1;j<num-i;j++) {
				System.out.print("  ");
			}
			k=1;
			for(j=0;j<=i;j++) {
				System.out.print(k+"   ");
				k=k*(i-j)/(j+1);
			}
			System.out.println();
		}
		scan.close();
	}
}
