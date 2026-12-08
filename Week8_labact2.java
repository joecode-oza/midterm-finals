package com.mycompany.week8_labact2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class Week8_labact2 {
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int pages = 0, read1 = 0;
        String name;
        LocalDate issueDate = null;
        LocalDate dueDate = null;
        
        
        while (true) {
            System.out.println("Type your name: ");
            name = input.nextLine().trim();
            
            if (!name.isEmpty() && name.matches("[a-zA-Z ]+")) {
                break; 
            }
            System.out.println("Error: Names must contain letters and spaces only.");
        }
        
        System.out.println("Welcome, " + name + "!");
        
       
        while (true) {
            try {
                System.out.println("How many pages does the book have: ");
                pages = Integer.parseInt(input.nextLine()); // Using nextLine avoids buffer bugs
                
                if (pages > 0) {
                    break;
                }
                System.out.println("Error: A book must have at least 1 page.");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid whole number.");
            }
        }
        
        
        while (true) {
            try {
                System.out.println("How many pages have you read already: ");
                read1 = Integer.parseInt(input.nextLine());
                
                if (read1 >= 0 && read1 <= pages) {
                    break;
                }
                System.out.println("Error: Pages read cannot be negative or exceed total book pages (" + pages + ").");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid whole number.");
            }
        }
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        
        
        while (true) {
            try {
                System.out.println("Enter issue date (MM/dd/yyyy): ");
                String issue_date_str = input.nextLine();
                issueDate = LocalDate.parse(issue_date_str, formatter);
                break; 
            } catch (DateTimeParseException e) {
                System.out.println("Error: Invalid date format! Please try again.");
            }
        }
        
      
        while (true) {
            try {
                System.out.println("Enter due date (MM/dd/yyyy): ");
                String due_date_str = input.nextLine();
                dueDate = LocalDate.parse(due_date_str, formatter);
                
                // Optional logical check: Due date shouldn't be before issue date
                if (!dueDate.isBefore(issueDate)) {
                    break;
                }
                System.out.println("Error: Due date cannot be earlier than the issue date (" + issueDate.format(formatter) + ").");
            } catch (DateTimeParseException e) {
                System.out.println("Error: Invalid date format! Please try again.");
            }
        }
        
       
        LocalDate today = LocalDate.now();
        long days_remain = ChronoUnit.DAYS.between(today, dueDate);
        
        double prcnt_book = ((double) read1 / pages) * 100;
        int pages_left = pages - read1;
        if( days_remain > 0){
            System.out.println("\nMessage!");
            System.out.printf("You have read %.2f%% of the book.%n", prcnt_book);
        
            long read_pace = (long) Math.ceil((double) pages_left / days_remain);
            System.out.println("You have " + days_remain + " day(s) remaining to return the book.");
            System.out.println("You still have " + pages_left + " page(s) left and you should read " + read_pace + " page(s) a day.");
        } else if (days_remain == 0){
            System.out.println("\nMessage!");
            System.out.printf("You have read %.2f%% of the book.%n", prcnt_book);
            System.out.println("The book is due TODAY! You have " + pages_left + " pages left to read.");
        } else {
            System.out.println("\nMessage!");
            System.out.printf("You have read %.2f%% of the book.%n", prcnt_book);
            System.out.println("The book is OVERDUE by " + Math.abs(days_remain) + " day(s). Please return the book immediately!");
        }
        input.close();
    }
}
