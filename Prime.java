/*
 * To print the prime number that satisfy the given condition.
 */
package com.Selfappln;
import java.util.*;

public class Prime {
	public static boolean prime(int n) {
		if(n<2) {
			return false;
		}
		else {
			for(int i=2;i<=Math.sqrt(n);i++) {
				if(n%i==0) {
					return false;
				}	
			}
			return true;
		}
	}
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter start and end range");
		int start=scan.nextInt();
		int end=scan.nextInt();
		for(int i=start;i<=end;i++) {
			if(prime(i) && prime(2*i+1)) {
				System.out.print(i+" ");
			}
		}
		scan.close();
	}
}

  