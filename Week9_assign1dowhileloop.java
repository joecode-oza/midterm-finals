package com.mycompany.week9_assign1dowhileloop;

import java.util.Scanner;
public class Week9_assign1dowhileloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        int x  = 0;
        do {
          System.out.println(name);
          x++;
       } while (x<5);
    }
}
