/*
 * Print array elements within the range of numbers
 */
package com.HandsOnappln;
import java.util.*;
public class Range {
	public static void main(String[] args) {
		System.out.println("Enter the size,mid range and max range:");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int mid=scan.nextInt();
		int max=scan.nextInt();
		int[] array=new int[n];
		for(int i=0;i<n;i++) {
			array[i]=scan.nextInt();
		}
		for(int i=0;i<n;i++) {
			if(array[i]<mid || array[i]>max) {
				System.out.print(array[i]+" ");
			}
		}
		scan.close();
	}
}
