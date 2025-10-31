package com.Selfappln;

import java.util.Scanner;

public class LibraryFineCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of days late: ");
        int days = sc.nextInt();

        double fine = 0.0;

        if (days <= 0) {
            System.out.println("No fine.");
        } else if (days <= 5) {
            fine = days * 0.50;
            System.out.println("The fine is: " + fine + " rupees");
        } else if (days <= 10) {
            // First 5 days: 0.50, Next (days - 5) days: 1.00
            fine = (5 * 0.50) + ((days - 5) * 1.00);
            System.out.println("The fine is: " + fine + " rupees");
        } else if (days <= 30) {
            // First 5 days: 0.50, Next 5 days: 1.00, Remaining: 5.00
            fine = (5 * 0.50) + (5 * 1.00) + ((days - 10) * 5.00);
            System.out.println("The fine is: " + fine + " rupees");
        } else {
            System.out.println("Your membership is cancelled.");
        }

        sc.close();
    }
}
