package com.mycompany.week7_assign1;

import java.util.Scanner;
public class Week7_assign1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num;
        
        System.out.println("Enter a number: ");
        num = input.nextInt();
        
        if (num % 2 != 0){
            System.out.println("It's an odd number!");
        } else {
            System.out.println("It's an even number!");
        }
    }
}
