/*
 * To get X,Y coordinate from the user and find the quadrant
 */
package com.HandsOnappln;
import java.util.*;
public class Quadrant {
	public static void main(String[] args) {
		System.out.println("Enter X,Y coordinate");
		Scanner scan=new Scanner(System.in);
		int x=scan.nextInt();
		int y=scan.nextInt();
		if(x==0 && y==0) {
			System.out.println("Origin");
		}
		else if(x>=0 && y>=0) {
			System.out.println("I quodrant");
		}
		else if(x<=0 && y>=0) {
			System.out.println("II quodrant");
		}
		else if(x<=0 && y<=0) {
			System.out.println("III quodrant");
		}
		else if(x>=0 && y<=0) {
			System.out.println("IV quodrant");
		}
		scan.close();
	}
}
