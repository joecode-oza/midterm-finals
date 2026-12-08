package com.mycompany.week13_assign2;

import java.util.Scanner;
public class Week13_assign2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[5];

        
        System.out.print("Enter 5 elements: ");
        for (int i = 0; i < 5; i++) {
            arr[i] = input.nextInt();
        }

        
        int highest = arr[0];
        for (int i = 1; i < 5; i++) {
            if (arr[i] > highest) {
                highest = arr[i];
            }
        }

        
        System.out.println("\nthe highest is: " + highest);
        System.out.println("\nthe difference from the highest are:\n");

        for (int i = 0; i < 5; i++) {
            int difference = highest - arr[i];
            System.out.println(highest + " - " + arr[i] + " = " + difference + "\n");
        }
        
        input.close();
    }
}
