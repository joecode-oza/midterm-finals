package com.mycompany.week7_assign2;

import java.util.Scanner;
public class Week7_assign2 {

    public static void main(String[] args) {
        
       Scanner input = new Scanner(System.in);
 
        System.out.println("Enter a letter: ");
        char letter = input.next().charAt(0);
        
        char ch = Character.toLowerCase(letter);
        
        if (ch >= 'a' && ch <='z'){
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println("It's a vowel.");
            } else {
                System.out.println("It's a consonant.");
            }
        } else {
            System.out.println("Error input!");
        }
        input.close();
    }
}
