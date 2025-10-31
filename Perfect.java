/*
 * To find perfect square numbers in the array
 */
package com.HandsOnappln;
import java.util.*;
public class Perfect {
	public static void main(String[] args) {
		System.out.println("Enter the size:");
		Scanner scan=new Scanner(System.in);
		int n=scan.nextInt();
		int[] array=new int[n];
		int count=0,square;
		for(int i=0;i<n;i++) {
			array[i]=scan.nextInt();
			square=(int)Math.sqrt(array[i]);
			if(square*square==array[i]) {
				count++;
			}
		}
		System.out.println(count);
		scan.close();
	}
}
