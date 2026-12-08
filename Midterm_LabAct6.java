package midterm_labact6;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Midterm_LabAct6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n==========================================");
            System.out.println("   OOP - MIDTERM LAB ACTIVITY #6 (JAVA)");
            System.out.println("==========================================");
            System.out.println("1. Program 1: Bank Account Balance");
            System.out.println("2. Program 2: Hospital Indoor Patient Database");
            System.out.println("3. Program 3: Professor -> Dean -> Executive");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runProgram1(scanner);
                    break;
                case "2":
                    runProgram2(scanner);
                    break;
                case "3":
                    runProgram3();
                    break;
                case "4":
                    running = false;
                    System.out.println("Exiting program. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }
        }

        scanner.close();
    }

    // =========================================================================
    // PROGRAM 1: Account Balance, Withdraw, Deposit
    // =========================================================================
    private static void runProgram1(Scanner scanner) {
        System.out.println("\n--- Program 1: Account Balance ---");
        double balance = readDouble(scanner, "Enter initial account balance: ");

        double withdrawAmount = readDouble(scanner, "How much amount do you want to withdraw? ");
        if (withdrawAmount < 0) {
            System.out.println("Withdrawal amount cannot be negative. Treating as 0.00.");
            withdrawAmount = 0;
        } else if (withdrawAmount > balance) {
            System.out.println("Warning: Withdrawal exceeds current balance. Withdrawing available balance of " + String.format("%.2f", balance) + ".");
            withdrawAmount = balance;
        }
        balance -= withdrawAmount;

        double depositAmount = readDouble(scanner, "How much amount do you want to deposit? ");
        if (depositAmount < 0) {
            System.out.println("Deposit amount cannot be negative. Treating as 0.00.");
            depositAmount = 0;
        }
        balance += depositAmount;

        System.out.printf("New account balance: %.2f%n", balance);
    }

    // =========================================================================
    // PROGRAM 2: Hospital Indoor Patient Database & Pediatric Filter
    // =========================================================================
    static class DateRecord {
        int year;
        int month;
        int day;

        DateRecord(int year, int month, int day) {
            this.year = year;
            this.month = month;
            this.day = day;
        }

        @Override
        public String toString() {
            return String.format("%04d-%02d-%02d", year, month, day);
        }
    }

    static class Patient {
        protected String name;
        protected DateRecord admissionDate;
        protected String disease;
        protected DateRecord dischargeDate;

        public void enterInformation(Scanner scanner) {
            System.out.print("Enter patient name: ");
            this.name = scanner.nextLine().trim();

            System.out.println("Enter Date of Admission:");
            this.admissionDate = readDate(scanner);

            System.out.print("Enter disease: ");
            this.disease = scanner.nextLine().trim();

            System.out.println("Enter Date of Discharge:");
            this.dischargeDate = readDate(scanner);
        }

        public void displayInformation() {
            System.out.println("Name: " + name
                    + " | Admitted: " + admissionDate
                    + " | Disease: " + disease
                    + " | Discharged: " + dischargeDate);
        }
    }

    static class PediatricPatient extends Patient {
        private int age;

        @Override
        public void enterInformation(Scanner scanner) {
            super.enterInformation(scanner);
            this.age = readInt(scanner, "Enter patient age (in years): ");
        }

        public boolean isPediatric() {
            return age < 12;
        }

        @Override
        public void displayInformation() {
            System.out.println("Name: " + name
                    + " | Age: " + age
                    + " | Admitted: " + admissionDate
                    + " | Disease: " + disease
                    + " | Discharged: " + dischargeDate);
        }
    }

    private static void runProgram2(Scanner scanner) {
        System.out.println("\n--- Program 2: Hospital Indoor Patient Database ---");
        List<PediatricPatient> patients = new ArrayList<>();
        int count = readInt(scanner, "How many indoor patients do you want to enter? ");

        for (int i = 0; i < count; i++) {
            System.out.println("\nEntering details for Patient #" + (i + 1) + ":");
            PediatricPatient patient = new PediatricPatient();
            patient.enterInformation(scanner);
            patients.add(patient);
        }

        System.out.println("\n--- All Patients in Database ---");
        if (patients.isEmpty()) {
            System.out.println("No patients recorded.");
        } else {
            for (PediatricPatient p : patients) {
                p.displayInformation();
            }
        }

        System.out.println("\n--- Pediatric Patients (Age less than 12 years) ---");
        boolean anyPediatric = false;
        for (PediatricPatient p : patients) {
            if (p.isPediatric()) {
                p.displayInformation();
                anyPediatric = true;
            }
        }
        if (!anyPediatric) {
            System.out.println("No pediatric patients found.");
        }
    }

    // =========================================================================
    // PROGRAM 3: Professor, Dean, and Executive Hierarchy
    // =========================================================================
    static class Professor {
        protected String name;
        protected double salary;

        public Professor(String name, double salary) {
            this.name = name;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Salary: " + String.format("%.2f", salary);
        }
    }

    static class Dean extends Professor {
        protected String department;

        public Dean(String name, double salary, String department) {
            super(name, salary);
            this.department = department;
        }

        @Override
        public String toString() {
            return "Dean -> Name: " + name
                    + ", Department: " + department
                    + ", Salary: " + String.format("%.2f", salary);
        }
    }

    static class Executive extends Dean {
        public Executive(String name, double salary, String department) {
            super(name, salary, department);
        }

        @Override
        public String toString() {
            return "Executive -> " + super.toString();
        }
    }

    private static void runProgram3() {
        System.out.println("\n--- Program 3: Professor / Dean / Executive Test ---");
        Professor prof = new Professor("Dr. Elena Reyes", 65000.00);
        Dean dean = new Dean("Dr. Marcus Santos", 110000.00, "Computer Science");
        Executive exec = new Executive("Dr. Clarissa Navarro", 175000.00, "Academic Affairs");

        System.out.println("Professor Object: " + prof.toString());
        System.out.println("Dean Object:      " + dean.toString());
        System.out.println("Executive Object: " + exec.toString());
    }

    // =========================================================================
    // Input Helpers
    // =========================================================================
    private static DateRecord readDate(Scanner scanner) {
        int year = readInt(scanner, "  Year (YYYY): ");
        int month = readInt(scanner, "  Month (1-12): ");
        int day = readInt(scanner, "  Day (1-31): ");
        return new DateRecord(year, month, day);
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
