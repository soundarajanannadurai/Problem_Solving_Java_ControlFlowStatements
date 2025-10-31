/*
 * to find frequency of a number
 */
package com.Selfappln;
import java.util.*;

public class Frequency {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a number");
		int num=scan.nextInt();
		int[] array=new int[10];
		while(num>0) {
			int i=num%10;
			array[i]++;
			num/=10;
		}
		for(int i=0;i<10;i++) {
			if(array[i]>0) {
				System.out.println(i+" occurs "+array[i]+" times");
			}
		}
		scan.close();
	}
}

