/*
 * To find the addition of 10
 */
package com.HandsOnappln;
import java.util.*;
public class Room {
	public static void main(String[] args) {
		System.out.println("Enter the room number:");
		Scanner scan=new Scanner(System.in);
		int num=scan.nextInt();
		System.out.println(num);
		for(int i=0;i<10;i++) {
			num=num+10;
			if(num>=100) {
				break;
			}
			System.out.println(num);
		}
		scan.close();
	}
}
