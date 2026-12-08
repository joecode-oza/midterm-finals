package com.mycompany.week9_assign1forloop;

import java.util.Scanner;
public class Week9_assign1forloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
  
        for(int x = 0;x<5;x++){
            System.out.println(name);
        }
    }
}
