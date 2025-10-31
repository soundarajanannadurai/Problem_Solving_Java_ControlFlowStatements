/*
 * to find count of even numbers in the array
 */
package com.HandsOnappln;
import java.util.*;
public class CountPen {
	public static void main(String[] args) {
		System.out.println("Enter the size:");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] array=new int[n];
		int count=0;
		for(int i=0;i<n;i++) {
			array[i]=scan.nextInt();
		}
		for(int i=1;i<n;i++) {
			if((array[i-1]%2!=0 && array[i]%2==0)) {
				count++;
			}
		}
		System.out.println(count);
		scan.close();
	}
}
