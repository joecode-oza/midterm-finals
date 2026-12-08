package com.mycompany.week9_assign2;

import java.util.Scanner;

public class Week9_assign2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        char contiChoice;

        do {
            int num;

            // Keep asking until the number is from 1-10
            do {
                System.out.println("Enter a number from 1-10: ");
                num = input.nextInt();

                if (num < 1 || num > 10) {
                    System.out.println("Invalid number! Please try again.");
                }
            } while (num < 1 || num > 10);

            // num is guaranteed to be 1-10 here
            if (num == 1) {
                System.out.println("One");
            } else if (num == 2) {
                System.out.println("Two");
            } else if (num == 3) {
                System.out.println("Three");
            } else if (num == 4) {
                System.out.println("Four");
            } else if (num == 5) {
                System.out.println("Five");
            } else if (num == 6) {
                System.out.println("Six");
            } else if (num == 7) {
                System.out.println("Seven");
            } else if (num == 8) {
                System.out.println("Eight");
            } else if (num == 9) {
                System.out.println("Nine");
            } else {
                System.out.println("Ten");
            }

            // Keep asking until the answer is y or n
            do {
                System.out.println("Do you want to continue? (y/n): ");
                contiChoice = Character.toLowerCase(input.next().charAt(0));

                if (contiChoice != 'y' && contiChoice != 'n') {
                    System.out.println("Invalid choice! Please enter y or n only.");
                }
            } while (contiChoice != 'y' && contiChoice != 'n');

        } while (contiChoice == 'y');

        System.out.println("Program terminated!");
    }
}