package com.mycompany.week7_labact1_7programs;

import java.util.Arrays;
import java.util.Scanner;
import java.util.LinkedHashSet;
import java.time.LocalDate;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

public class Week7_labact1_7programs {
    static Scanner input = new Scanner(System.in);
    
    public static void real_num(){
        double[] arr = new double[10];
        System.out.println("=================================");
        System.out.println("Enter 10 real numbers: ");
        
        for(int i = 0; i < 10; i++){
            arr[i] = input.nextDouble();
            }
        double sumPos = 0;
        int counter = 0;
        double avgPos = 0;
        
        for(int i = 0; i<10; i++){
            if(arr[i] > 0) {
                sumPos += arr[i];
                counter++;
                avgPos = sumPos/counter;
                }
            }
        for(int i = 0; i<10; i++){
              if (arr[i] < 0){
                counter++;
                }
            }
        double min = arr[0];
        
        for(int i = 1; i<10; i++){
            if(arr[i] < min){
                min = arr[i];
                }
            }
        System.out.println("=================================");
        System.out.println("Sum of the positive integers:" + sumPos);
        System.out.println("Average of the positive integers:" + avgPos);
        System.out.println("Minimum value:" + min);
        System.out.println("=================================");
    }
    
    public static void dupli(){
    int[] arr = new int[8];
    System.out.println("=================================");
    System.out.println("Enter 8 integer numbers: ");

    for(int i = 0; i < 8; i++){
        arr[i] = input.nextInt();
    }

    // Task 1: Remove duplicates
    LinkedHashSet<Integer> set = new LinkedHashSet<>();
    for(int num : arr){
        set.add(num);
    }

    int[] unique = new int[set.size()];
    int index = 0;
    for(int num : set){
        unique[index++] = num;
    }

    System.out.println("=================================");
    System.out.println("Array without duplicates: " + Arrays.toString(unique));

    if(unique.length < 2){
        System.out.println("Not enough distinct elements to find the second largest/smallest.");
        System.out.println("=================================");
        return;
    }

    // Task 2 & 3: Second largest and second smallest
    int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
    int smallest = Integer.MAX_VALUE, secondSmallest = Integer.MAX_VALUE;

    for(int num : unique){
        if(num > largest){
            secondLargest = largest;
            largest = num;
        } else if(num > secondLargest){
            secondLargest = num;
        }

        if(num < smallest){
            secondSmallest = smallest;
            smallest = num;
        } else if(num < secondSmallest){
            secondSmallest = num;
        }
    }

    System.out.println("Second largest element: " + secondLargest);
    System.out.println("Second smallest element: " + secondSmallest);
    System.out.println("=================================");
}
    
    
    static void del_elements() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Data in Array: ");
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Stored Data in Array: ");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();

        System.out.print("Enter poss. of Element to Delete: ");
        int pos = sc.nextInt();

        if (pos < 1 || pos > arr.length) {
            System.out.println("Invalid position!");
            return;
        }

        // shift elements left, starting at the deleted position
        for (int i = pos - 1; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }

        System.out.print("New data in Array: ");
        for (int i = 0; i < arr.length - 1; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // Program 4: Odd-Even elements in an array
    static void odd_even_elements() {
        System.out.println("=================================");
        System.out.print("Enter Size of Array : ");
        int n = input.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter any " + n + " elements in Array:");
        for (int i = 0; i < n; i++) {
            arr[i] = input.nextInt();
        }

        System.out.print("Even Elements: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();

        System.out.print("Odd Elements: ");
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 != 0) {
                System.out.print(arr[i] + " ");
            }
        }
        System.out.println();
        System.out.println("=================================");
    }

    // Program 5: Star-A triangle pattern
    static void triangle_A() {
        int rows = 4;

        System.out.println("=================================");
        for (int i = 1; i <= rows; i++) {
            System.out.print("*");
            for (int j = 1; j < i; j++) {
                System.out.print("A*");
            }
            System.out.println();
        }
        System.out.println("=================================");
    }

    // Program 6 (a): Student class with setters, getters and integrity checks
    static class Student {
        private String studentNo;
        private String studentName;
        private LocalDate dateOfBirth;
        private int tariffPoints;

        // class variable: incremented every time a Student is created
        private static int noOfStudents = 0;

        // Program 6 (b): default constructor
        public Student() {
            this.studentNo = "not known";
            this.studentName = "not known";
            this.dateOfBirth = LocalDate.of(1995, 1, 1);
            this.tariffPoints = 20;
            noOfStudents++;
        }

        // Program 6 (b): constructor with 4 parameters
        public Student(String studentNo, String studentName, LocalDate dateOfBirth, int tariffPoints) {
            // start from safe defaults, then let the setters apply integrity checks
            this.studentNo = "not known";
            this.studentName = "not known";
            this.dateOfBirth = LocalDate.of(1995, 1, 1);
            this.tariffPoints = 20;

            setStudentNo(studentNo);
            setStudentName(studentName);
            setDateOfBirth(dateOfBirth);
            setTariffPoints(tariffPoints);
            noOfStudents++;
        }

        // Getters
        public String getStudentNo() { return studentNo; }
        public String getStudentName() { return studentName; }
        public LocalDate getDateOfBirth() { return dateOfBirth; }
        public int getTariffPoints() { return tariffPoints; }
        public static int getNoOfStudents() { return noOfStudents; }

        // Setters (with integrity checks)
        public void setStudentNo(String studentNo) {
            if (studentNo == null || studentNo.trim().isEmpty()) {
                System.out.println("Invalid student number. Value not changed.");
                return;
            }
            this.studentNo = studentNo;
        }

        public void setStudentName(String studentName) {
            if (studentName == null || studentName.trim().isEmpty()) {
                System.out.println("Invalid student name. Value not changed.");
                return;
            }
            this.studentName = studentName;
        }

        public void setDateOfBirth(LocalDate dateOfBirth) {
            if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
                System.out.println("Invalid date of birth. Value not changed.");
                return;
            }
            this.dateOfBirth = dateOfBirth;
        }

        public void setTariffPoints(int tariffPoints) {
            if (tariffPoints < 20 || tariffPoints > 280) {
                System.out.println("Invalid tariff points (" + tariffPoints
                        + "). Must be between 20 and 280. Value not changed.");
                return;
            }
            this.tariffPoints = tariffPoints;
        }

        public void display() {
            System.out.println("Student No    : " + studentNo);
            System.out.println("Student Name  : " + studentName);
            System.out.println("Date of Birth : " + dateOfBirth);
            System.out.println("Tariff Points : " + tariffPoints);
        }
    }

    // Program 6 (c): show how both constructors are used to create objects
    static void student_info() {
        System.out.println("=================================");
        System.out.println("Student 1 (default constructor):");
        Student s1 = new Student();
        s1.display();

        System.out.println("---------------------------------");
        System.out.println("Student 2 (4-parameter constructor):");
        Student s2 = new Student("2024-0001", "Juan Dela Cruz", LocalDate.parse("2005-03-15"), 240);
        s2.display();

        System.out.println("---------------------------------");
        System.out.println("Student 3 (invalid tariff points test):");
        Student s3 = new Student("2024-0002", "Maria Santos", LocalDate.parse("2004-11-02"), 500);
        s3.display();

        System.out.println("---------------------------------");
        System.out.println("Number of students created: " + Student.getNoOfStudents());
        System.out.println("=================================");
    }

    // Program 7: read tab separated records from a text file and store them in a "database" (no SQL)
    static void database_num() {
        System.out.println("=================================");
        System.out.print("Enter path of the text file (e.g. employee.txt): ");
        String path = input.next();

        // in-memory table: each record is {eno, ename, mobile}
        ArrayList<String[]> records = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {
            String line = br.readLine(); // first line is the header: eno ename mobile
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\t");
                if (parts.length < 3) {
                    System.out.println("Skipped invalid line: " + line);
                    continue;
                }
                records.add(new String[]{parts[0].trim(), parts[1].trim(), parts[2].trim()});
            }
        } catch (IOException e) {
            System.out.println("Could not read file: " + e.getMessage());
            System.out.println("=================================");
            return;
        }

        // save the records into the database file
        try (PrintWriter pw = new PrintWriter(new FileWriter("emp_database.csv"))) {
            pw.println("eno,ename,mobile");
            for (String[] r : records) {
                pw.println(r[0] + "," + r[1] + "," + r[2]);
            }
        } catch (IOException e) {
            System.out.println("Could not write database file: " + e.getMessage());
            System.out.println("=================================");
            return;
        }
        System.out.println(records.size() + " record(s) inserted into emp_database.csv");

        // show the table
        System.out.println("---------------------------------");
        System.out.printf("%-6s %-16s %-12s%n", "eno", "ename", "mobile");
        for (String[] r : records) {
            System.out.printf("%-6s %-16s %-12s%n", r[0], r[1], r[2]);
        }
        System.out.println("=================================");
    }

    public static void main(String[] args) {
        String contiChoice;
        
        do{
        System.out.println("=================================");
        System.out.println("1. Real Number Computer");
        System.out.println("2. Duplicate-Largest-Smallest");
        System.out.println("3. Delete Elements");
        System.out.println("4. Odd-Even");
        System.out.println("5. A*");
        System.out.println("6. Tariff Points");
        System.out.println("7. Database");
        System.out.println("Choose a program to run: ");
        int choice = input.nextInt();
        
        switch(choice){
            case 1:
                real_num();
                break;
            case 2:
                dupli();
                break;
            case 3:
                del_elements();
                break;
            case 4:
                odd_even_elements();
                break;
            case 5:
                triangle_A();
                break;
            case 6:
                student_info();
                break;
            case 7:
                database_num();
                break;
            }
        System.out.println("Do you want to continue?: ");
        contiChoice = input.next();
        }
        while(contiChoice.equalsIgnoreCase("YES"));
        System.out.println("Program Terminated. Thank you!");
        input.close();

    }
}