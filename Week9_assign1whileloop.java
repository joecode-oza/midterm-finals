package com.mycompany.week9_assign1whileloop;

import java.util.Scanner;
public class Week9_assign1whileloop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter your name: ");
        String name = input.nextLine();
        int x  = 0;
        
       while(x<5){
           System.out.println(name);
           x++;
       }
    }
}
