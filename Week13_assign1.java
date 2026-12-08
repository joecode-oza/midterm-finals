package com.mycompany.week13_assign1;

import java.util.Scanner;

public class Week13_assign1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] arr = new int[10];
        
        System.out.print("Enter 10 numbers: ");
        
        for(int i = 0; i < 10; i++){
            arr[i] = input.nextInt();
            
        }
        
        for (int i = 0; i < 10; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        input.close();
    }
}