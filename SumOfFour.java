/*
 * to find sum of four numbers and compare with total
 */
package com.HandsOnappln;
import java.util.*;
public class SumOfFour {
	public static void main(String[] args) {
		System.out.println("Enter total and No. of rabbits,deer,bird and sqrells:");
		Scanner scan=new Scanner(System.in);
		int total=scan.nextInt();
		int rabbit=scan.nextInt();
		int deer=scan.nextInt();
		int bird=scan.nextInt();
		int sqre=scan.nextInt();
		int sum=rabbit+deer+bird+sqre;
		if(total==sum) {
			System.out.println("Baby lion is well behaved");
		}
		else if(total>sum) {
			System.out.println("Baby lion is mischievous");
		}
		else {
			System.out.println("Counted wrongly");
		}
		scan.close();
	}
}
