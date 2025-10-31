/*
 * Calculate sum of digits of the array
 */
package com.HandsOnappln;
import java.util.*;
public class BucketID {
	public static void main(String[] args) {
		System.out.println("Enter the size:");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] array=new int[n];
		for(int i=0;i<n;i++) {
			array[i]=scan.nextInt();
		}
		for(int i=0;i<n;i++) {
			int sum=0;
			while(array[i]>0) {
				sum=sum+(array[i]%10);
				array[i]=array[i]/10;
			}
			System.out.print(sum+" ");
		}
		scan.close();
	}
}
