
package midterm_labact4;

import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Midterm_LabAct4 {

    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n====================================================");
            System.out.println("        OOPR MIDTERM - ACTIVITY 4 (PROG 18 - 27)     ");
            System.out.println("====================================================");
            System.out.println("18. Smart Payslip Generator (Single Employee)");
            System.out.println("19. Student Information & Tuition Fee Billing System");
            System.out.println("20. Customer Purchase Order with Receipt System");
            System.out.println("21. Simple Ticketing System (Plain Ticket)");
            System.out.println("22. Simple Reservation and Billing System");
            System.out.println("23. Simple CRS - Car Rental System");
            System.out.println("24. Simple ROS - Restaurant Ordering System");
            System.out.println("25. Simple Flower Reservation with Billing System");
            System.out.println("26. KMART Korean Noodles Purchase Order System");
            System.out.println("27. Car and Motor Parking Reservation & Billing System");
            System.out.println("0.  Exit");
            System.out.print("Select a program to run (18-27 or 0): ");

            int choice = readInt(scanner);
            System.out.println();

            switch (choice) {
                case 18 -> runProgramming18(scanner);
                case 19 -> runProgramming19(scanner);
                case 20 -> runProgramming20(scanner);
                case 21 -> runProgramming21(scanner);
                case 22 -> runProgramming22(scanner);
                case 23 -> runProgramming23(scanner);
                case 24 -> runProgramming24(scanner);
                case 25 -> runProgramming25(scanner);
                case 26 -> runProgramming26(scanner);
                case 27 -> runProgramming27(scanner);
                case 0 -> {
                    running = false;
                    System.out.println("Exiting Activity 4 Suite. Goodbye!");
                }
                default -> System.out.println("Invalid selection. Please enter 18-27 or 0.");
            }
        }

        scanner.close();
    }

    // -------------------------------------------------------------------------
    // Programming 18: Smart Payslip Generator (Single Employee)
    // -------------------------------------------------------------------------
    private static void runProgramming18(Scanner scanner) {
        System.out.print("Employee Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Employee ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Department: ");
        String dept = scanner.nextLine().trim();
        System.out.print("Basic Monthly Salary: ");
        double basicSalary = readDouble(scanner);

        System.out.print("Payroll Start Date (YYYY-MM-DD): ");
        String startDate = scanner.nextLine().trim();
        System.out.print("Payroll End Date (YYYY-MM-DD): ");
        String endDate = scanner.nextLine().trim();
        System.out.print("Payout Date (YYYY-MM-DD): ");
        String payoutDate = scanner.nextLine().trim();

        System.out.print("Total Regular Hours Worked: ");
        double regHours = readDouble(scanner);
        System.out.print("Overtime Hours Worked: ");
        double otHours = readDouble(scanner);
        System.out.print("Number of Absent Days: ");
        double absentDays = readDouble(scanner);

        System.out.print("Rice Allowance: ");
        double riceAllowance = readDouble(scanner);
        System.out.print("Transportation Allowance: ");
        double transpoAllowance = readDouble(scanner);
        System.out.print("Communication Allowance: ");
        double commAllowance = readDouble(scanner);

        System.out.print("SSS Contribution: ");
        double sss = readDouble(scanner);
        System.out.print("PhilHealth Contribution: ");
        double philhealth = readDouble(scanner);
        System.out.print("PAG-IBIG Contribution: ");
        double pagibig = readDouble(scanner);
        System.out.print("Withholding Tax: ");
        double tax = readDouble(scanner);
        System.out.print("Other Deductions: ");
        double otherDeductions = readDouble(scanner);

        double hourlyRate = basicSalary / 160.0;
        double dailyRate = basicSalary / 20.0;
        double regularPay = regHours * hourlyRate;
        double overtimePay = otHours * (hourlyRate * 1.25);
        double absenceDeduction = absentDays * dailyRate;
        double totalAllowances = riceAllowance + transpoAllowance + commAllowance;
        double grossPay = regularPay + overtimePay + totalAllowances;
        double totalDeductions = sss + philhealth + pagibig + tax + otherDeductions + absenceDeduction;
        double netPay = grossPay - totalDeductions;

        System.out.println("\n*** Smart Employee Payslip ***");
        System.out.println("----------------------------------------");
        System.out.println("Employee Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Employee ID:", id);
        System.out.printf("%-24s %s%n", "Department:", dept);
        System.out.println("----------------------------------------");
        System.out.println("Payroll Summary");
        System.out.printf("%-24s %s to %s%n", "Pay Period:", startDate, endDate);
        System.out.printf("%-24s %s%n", "Payout Date:", payoutDate);
        System.out.println("----------------------------------------");
        System.out.println("Earnings");
        System.out.printf("%-24s %12.2f%n", "Regular Pay:", regularPay);
        System.out.printf("%-24s %12.2f%n", "Overtime Pay:", overtimePay);
        System.out.printf("%-24s %12.2f%n", "Total Allowances:", totalAllowances);
        System.out.printf("%-24s %12.2f%n", "Gross Pay:", grossPay);
        System.out.println("----------------------------------------");
        System.out.println("Allowances Breakdown");
        System.out.printf("%-24s %12.2f%n", "Rice Allowance:", riceAllowance);
        System.out.printf("%-24s %12.2f%n", "Transportation Allowance:", transpoAllowance);
        System.out.printf("%-24s %12.2f%n", "Communication Allowance:", commAllowance);
        System.out.println("----------------------------------------");
        System.out.println("Deductions");
        System.out.printf("%-24s %12.2f%n", "SSS:", sss);
        System.out.printf("%-24s %12.2f%n", "PhilHealth:", philhealth);
        System.out.printf("%-24s %12.2f%n", "PAG-IBIG:", pagibig);
        System.out.printf("%-24s %12.2f%n", "Withholding Tax:", tax);
        System.out.printf("%-24s %12.2f%n", "Absence Deduction:", absenceDeduction);
        System.out.printf("%-24s %12.2f%n", "Other Deductions:", otherDeductions);
        System.out.printf("%-24s %12.2f%n", "Total Deductions:", totalDeductions);
        System.out.println("========================================");
        System.out.printf("%-24s %12.2f%n", "Net Pay:", netPay);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 19: Student Information and Tuition Fee Billing System
    // -------------------------------------------------------------------------
    private static void runProgramming19(Scanner scanner) {
        System.out.print("Student Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Course/Program: ");
        String course = scanner.nextLine().trim();
        System.out.print("Year Level: ");
        String yearLevel = scanner.nextLine().trim();

        System.out.print("Number of Units Enrolled: ");
        int units = readInt(scanner);
        System.out.print("Tuition Fee per Unit: ");
        double feePerUnit = readDouble(scanner);
        System.out.print("Miscellaneous Fee: ");
        double miscFee = readDouble(scanner);

        System.out.print("Laboratory Fee: ");
        double labFee = readDouble(scanner);
        System.out.print("Library Fee: ");
        double libraryFee = readDouble(scanner);
        System.out.print("Other Fees: ");
        double otherFees = readDouble(scanner);

        System.out.print("Down Payment: ");
        double downPayment = readDouble(scanner);
        System.out.print("Scholarship Discount: ");
        double scholarshipDiscount = readDouble(scanner);

        double tuitionFeeTotal = units * feePerUnit;
        double totalAdditionalFees = labFee + libraryFee + otherFees;
        double grossTotalFee = tuitionFeeTotal + miscFee + totalAdditionalFees;
        double discountAmount = scholarshipDiscount;
        double netTotalFee = grossTotalFee - discountAmount;
        double balance = netTotalFee - downPayment;

        System.out.println("\n*** STUDENT TUITION BILLING SYSTEM ***");
        System.out.println("----------------------------------------");
        System.out.println("Student Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Student ID:", id);
        System.out.printf("%-24s %s%n", "Course:", course);
        System.out.printf("%-24s %s%n", "Year Level:", yearLevel);
        System.out.println("----------------------------------------");
        System.out.println("Enrollment Summary");
        System.out.printf("%-24s %d%n", "Units Enrolled:", units);
        System.out.printf("%-24s %12.2f%n", "Tuition per Unit:", feePerUnit);
        System.out.printf("%-24s %12.2f%n", "Tuition Fee Total:", tuitionFeeTotal);
        System.out.println("----------------------------------------");
        System.out.println("Fees Breakdown");
        System.out.printf("%-24s %12.2f%n", "Miscellaneous Fee:", miscFee);
        System.out.printf("%-24s %12.2f%n", "Laboratory Fee:", labFee);
        System.out.printf("%-24s %12.2f%n", "Library Fee:", libraryFee);
        System.out.printf("%-24s %12.2f%n", "Other Fees:", otherFees);
        System.out.printf("%-24s %12.2f%n", "Gross Total Fee:", grossTotalFee);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %12.2f%n", "Scholarship Discount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Net Total Fee:", netTotalFee);
        System.out.printf("%-24s %12.2f%n", "Down Payment:", downPayment);
        System.out.printf("%-24s %12.2f%n", "Remaining Balance:", balance);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 20: Customer Purchase Order with Receipt System
    // -------------------------------------------------------------------------
    private static void runProgramming20(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();

        int itemCount = 0;
        while (itemCount < 3) {
            System.out.print("Number of items to purchase (minimum 3): ");
            itemCount = readInt(scanner);
            if (itemCount < 3) {
                System.out.println("Please enter at least 3 items.");
            }
        }

        String[] itemNames = new String[itemCount];
        int[] quantities = new int[itemCount];
        double[] prices = new double[itemCount];
        double[] totals = new double[itemCount];
        double subtotal = 0.0;

        for (int i = 0; i < itemCount; i++) {
            System.out.println("Item #" + (i + 1));
            System.out.print("  Item Name: ");
            itemNames[i] = scanner.nextLine().trim();
            System.out.print("  Quantity: ");
            quantities[i] = readInt(scanner);
            System.out.print("  Price per Item: ");
            prices[i] = readDouble(scanner);
            totals[i] = quantities[i] * prices[i];
            subtotal += totals[i];
        }

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Amount Tendered by Customer: ");
        double amountTendered = readDouble(scanner);

        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalAmountDue = subtotal - discountAmount;
        double change = amountTendered - totalAmountDue;

        System.out.println("\n******** CUSTOMER RECEIPT ********");
        System.out.println("Customer Details");
        System.out.printf("%-22s %s%n", "Name:", name);
        System.out.printf("%-22s %s%n", "Customer ID:", id);
        System.out.println("--------------------------------------------------------");
        System.out.println("Purchased Items");
        System.out.printf("%-22s %8s %12s %12s%n", "Item Name", "Quantity", "Price", "Total");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < itemCount; i++) {
            System.out.printf("%-22s %8d %12.2f %12.2f%n", itemNames[i], quantities[i], prices[i], totals[i]);
        }
        System.out.println("--------------------------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Amount Due:", totalAmountDue);
        System.out.printf("%-24s %12.2f%n", "Amount Tendered:", amountTendered);
        System.out.printf("%-24s %12.2f%n", "Change:", change);
        System.out.println("========================================================");
    }

    // -------------------------------------------------------------------------
    // Programming 21: Simple Ticketing System (Plain Ticket)
    // -------------------------------------------------------------------------
    private static void runProgramming21(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Event Name: ");
        String eventName = scanner.nextLine().trim();
        System.out.print("Ticket Type (e.g., Regular, VIP): ");
        String ticketType = scanner.nextLine().trim();
        System.out.print("Ticket Price: ");
        double ticketPrice = readDouble(scanner);
        System.out.print("Number of Tickets: ");
        int numTickets = readInt(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Amount Tendered: ");
        double amountTendered = readDouble(scanner);

        double totalTicketCost = ticketPrice * numTickets;
        double discountAmount = totalTicketCost * (discountPercent / 100.0);
        double finalAmountDue = totalTicketCost - discountAmount;
        double change = amountTendered - finalAmountDue;

        System.out.println("\n******** EVENT TICKET ********");
        System.out.println("----------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.println("----------------------------------------");
        System.out.println("Ticket Information");
        System.out.printf("%-24s %s%n", "Event Name:", eventName);
        System.out.printf("%-24s %s%n", "Ticket Type:", ticketType);
        System.out.printf("%-24s %12.2f%n", "Ticket Price:", ticketPrice);
        System.out.printf("%-24s %d%n", "Number of Tickets:", numTickets);
        System.out.printf("%-24s %12.2f%n", "Total Ticket Cost:", totalTicketCost);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Final Amount Due:", finalAmountDue);
        System.out.printf("%-24s %12.2f%n", "Amount Tendered:", amountTendered);
        System.out.printf("%-24s %12.2f%n", "Change:", change);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 22: Simple Reservation and Billing System
    // -------------------------------------------------------------------------
    private static void runProgramming22(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Reservation Type (e.g., Room, Cottage, Table): ");
        String resType = scanner.nextLine().trim();
        System.out.print("Number of Days / Hours Reserved: ");
        double duration = readDouble(scanner);
        System.out.print("Rate per Day / Hour: ");
        double rate = readDouble(scanner);

        System.out.print("Food Charges: ");
        double foodCharges = readDouble(scanner);
        System.out.print("Service Charges: ");
        double serviceCharges = readDouble(scanner);
        System.out.print("Other Charges: ");
        double otherCharges = readDouble(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Down Payment: ");
        double downPayment = readDouble(scanner);

        double reservationCost = duration * rate;
        double totalAdditionalCharges = foodCharges + serviceCharges + otherCharges;
        double subtotal = reservationCost + totalAdditionalCharges;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalBill = subtotal - discountAmount;
        double remainingBalance = totalBill - downPayment;

        System.out.println("\n******** RESERVATION BILLING ********");
        System.out.println("----------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.println("----------------------------------------");
        System.out.println("Reservation Details");
        System.out.printf("%-24s %s%n", "Reservation Type:", resType);
        System.out.printf("%-24s %.2f%n", "Duration (Days/Hours):", duration);
        System.out.printf("%-24s %12.2f%n", "Rate:", rate);
        System.out.printf("%-24s %12.2f%n", "Reservation Cost:", reservationCost);
        System.out.println("----------------------------------------");
        System.out.println("Charges Breakdown");
        System.out.printf("%-24s %12.2f%n", "Food Charges:", foodCharges);
        System.out.printf("%-24s %12.2f%n", "Service Charges:", serviceCharges);
        System.out.printf("%-24s %12.2f%n", "Other Charges:", otherCharges);
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Bill:", totalBill);
        System.out.printf("%-24s %12.2f%n", "Down Payment:", downPayment);
        System.out.printf("%-24s %12.2f%n", "Remaining Balance:", remainingBalance);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 23: Simple CRS - Car Rental System
    // -------------------------------------------------------------------------
    private static void runProgramming23(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Driver's License Number: ");
        String license = scanner.nextLine().trim();

        System.out.print("Vehicle Type (e.g., Sedan, SUV, Van): ");
        String vehicleType = scanner.nextLine().trim();
        System.out.print("Vehicle Model: ");
        String vehicleModel = scanner.nextLine().trim();
        System.out.print("Rental Rate per Day: ");
        double ratePerDay = readDouble(scanner);

        System.out.print("Number of Rental Days: ");
        int rentalDays = readInt(scanner);
        System.out.print("Pickup Date (YYYY-MM-DD): ");
        String pickupDate = scanner.nextLine().trim();
        System.out.print("Return Date (YYYY-MM-DD): ");
        String returnDate = scanner.nextLine().trim();

        System.out.print("Insurance Fee: ");
        double insuranceFee = readDouble(scanner);
        System.out.print("Fuel Charge: ");
        double fuelCharge = readDouble(scanner);
        System.out.print("Other Charges: ");
        double otherCharges = readDouble(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Amount Paid: ");
        double amountPaid = readDouble(scanner);

        double rentalCost = ratePerDay * rentalDays;
        double totalAdditionalCharges = insuranceFee + fuelCharge + otherCharges;
        double subtotal = rentalCost + totalAdditionalCharges;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalAmountDue = subtotal - discountAmount;

        boolean hasChange = amountPaid >= totalAmountDue;
        double changeOrBalance = hasChange ? (amountPaid - totalAmountDue) : (totalAmountDue - amountPaid);

        System.out.println("\n******** CAR RENTAL RECEIPT ********");
        System.out.println("----------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.printf("%-24s %s%n", "Driver's License Number:", license);
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Information");
        System.out.printf("%-24s %s%n", "Vehicle Type:", vehicleType);
        System.out.printf("%-24s %s%n", "Vehicle Model:", vehicleModel);
        System.out.printf("%-24s %12.2f%n", "Rate per Day:", ratePerDay);
        System.out.println("----------------------------------------");
        System.out.println("Rental Summary");
        System.out.printf("%-24s %s%n", "Pickup Date:", pickupDate);
        System.out.printf("%-24s %s%n", "Return Date:", returnDate);
        System.out.printf("%-24s %d%n", "Number of Days:", rentalDays);
        System.out.printf("%-24s %12.2f%n", "Rental Cost:", rentalCost);
        System.out.println("----------------------------------------");
        System.out.println("Charges Breakdown");
        System.out.printf("%-24s %12.2f%n", "Insurance Fee:", insuranceFee);
        System.out.printf("%-24s %12.2f%n", "Fuel Charge:", fuelCharge);
        System.out.printf("%-24s %12.2f%n", "Other Charges:", otherCharges);
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Amount Due:", totalAmountDue);
        System.out.printf("%-24s %12.2f%n", "Amount Paid:", amountPaid);
        System.out.printf("%-24s %12.2f%n", hasChange ? "Change:" : "Remaining Balance:", changeOrBalance);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 24: Simple ROS - Restaurant Ordering System
    // -------------------------------------------------------------------------
    private static void runProgramming24(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Order Type (Dine-In or Takeout): ");
        String orderType = scanner.nextLine().trim();

        int itemCount = 0;
        while (itemCount < 3) {
            System.out.print("Number of menu items (minimum 3): ");
            itemCount = readInt(scanner);
            if (itemCount < 3) {
                System.out.println("Please enter at least 3 menu items.");
            }
        }

        String[] itemNames = new String[itemCount];
        int[] quantities = new int[itemCount];
        double[] prices = new double[itemCount];
        double[] totals = new double[itemCount];
        double subtotal = 0.0;

        for (int i = 0; i < itemCount; i++) {
            System.out.println("Menu Item #" + (i + 1));
            System.out.print("  Item Name: ");
            itemNames[i] = scanner.nextLine().trim();
            System.out.print("  Quantity: ");
            quantities[i] = readInt(scanner);
            System.out.print("  Price per Item: ");
            prices[i] = readDouble(scanner);
            totals[i] = quantities[i] * prices[i];
            subtotal += totals[i];
        }

        System.out.print("Service Charge (Dine-In only, 0 if Takeout): ");
        double serviceCharge = readDouble(scanner);
        System.out.print("Packaging Fee (Takeout only, 0 if Dine-In): ");
        double packagingFee = readDouble(scanner);

        boolean isTakeout = orderType.equalsIgnoreCase("Takeout") || orderType.equalsIgnoreCase("Take-out");
        double applicableCharge = isTakeout ? packagingFee : serviceCharge;
        String chargeLabel = isTakeout ? "Packaging Fee:" : "Service Charge:";

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Amount Tendered: ");
        double amountTendered = readDouble(scanner);

        double totalBeforeDiscount = subtotal + applicableCharge;
        double discountAmount = totalBeforeDiscount * (discountPercent / 100.0);
        double totalAmountDue = totalBeforeDiscount - discountAmount;
        double change = amountTendered - totalAmountDue;

        System.out.println("\n******** RESTAURANT RECEIPT ********");
        System.out.println("Customer Details");
        System.out.printf("%-22s %s%n", "Name:", name);
        System.out.printf("%-22s %s%n", "Order Type:", orderType);
        System.out.println("--------------------------------------------------------");
        System.out.println("Order Summary");
        System.out.printf("%-22s %8s %12s %12s%n", "Item Name", "Quantity", "Price", "Total");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < itemCount; i++) {
            System.out.printf("%-22s %8d %12.2f %12.2f%n", itemNames[i], quantities[i], prices[i], totals[i]);
        }
        System.out.println("--------------------------------------------------------");
        System.out.println("Billing Summary");
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.printf("%-24s %12.2f%n", chargeLabel, applicableCharge);
        System.out.printf("%-24s %12.2f%n", "Total Before Discount:", totalBeforeDiscount);
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Amount Due:", totalAmountDue);
        System.out.printf("%-24s %12.2f%n", "Amount Tendered:", amountTendered);
        System.out.printf("%-24s %12.2f%n", "Change:", change);
        System.out.println("========================================================");
    }

    // -------------------------------------------------------------------------
    // Programming 25: Simple Flower Reservation with Billing System
    // -------------------------------------------------------------------------
    private static void runProgramming25(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();

        System.out.print("Flower Type (e.g., Roses, Tulips, Sunflowers): ");
        String flowerType = scanner.nextLine().trim();
        System.out.print("Arrangement Type (e.g., Bouquet, Vase, Box): ");
        String arrangementType = scanner.nextLine().trim();
        System.out.print("Price per Arrangement: ");
        double pricePerArrangement = readDouble(scanner);
        System.out.print("Quantity: ");
        int quantity = readInt(scanner);
        System.out.print("Reservation Date (YYYY-MM-DD): ");
        String reservationDate = scanner.nextLine().trim();
        System.out.print("Pickup/Delivery Date (YYYY-MM-DD): ");
        String deliveryDate = scanner.nextLine().trim();

        System.out.print("Delivery Fee: ");
        double deliveryFee = readDouble(scanner);
        System.out.print("Customization Fee: ");
        double customizationFee = readDouble(scanner);
        System.out.print("Other Charges: ");
        double otherCharges = readDouble(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Down Payment: ");
        double downPayment = readDouble(scanner);

        double reservationCost = pricePerArrangement * quantity;
        double totalAdditionalCharges = deliveryFee + customizationFee + otherCharges;
        double subtotal = reservationCost + totalAdditionalCharges;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalBill = subtotal - discountAmount;
        double remainingBalance = totalBill - downPayment;

        System.out.println("\n******** FLOWER RESERVATION RECEIPT ********");
        System.out.println("--------------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.printf("%-24s %s%n", "Contact Number:", contact);
        System.out.println("--------------------------------------------");
        System.out.println("Reservation Summary");
        System.out.printf("%-24s %s%n", "Flower Type:", flowerType);
        System.out.printf("%-24s %s%n", "Arrangement Type:", arrangementType);
        System.out.printf("%-24s %d%n", "Quantity:", quantity);
        System.out.printf("%-24s %12.2f%n", "Price per Arrangement:", pricePerArrangement);
        System.out.printf("%-24s %12.2f%n", "Reservation Cost:", reservationCost);
        System.out.printf("%-24s %s%n", "Reservation Date:", reservationDate);
        System.out.printf("%-24s %s%n", "Pickup/Delivery Date:", deliveryDate);
        System.out.println("--------------------------------------------");
        System.out.println("Charges Breakdown");
        System.out.printf("%-24s %12.2f%n", "Delivery Fee:", deliveryFee);
        System.out.printf("%-24s %12.2f%n", "Customization Fee:", customizationFee);
        System.out.printf("%-24s %12.2f%n", "Other Charges:", otherCharges);
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.println("--------------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Bill:", totalBill);
        System.out.printf("%-24s %12.2f%n", "Down Payment:", downPayment);
        System.out.printf("%-24s %12.2f%n", "Remaining Balance:", remainingBalance);
        System.out.println("============================================");
    }

    // -------------------------------------------------------------------------
    // Programming 26: KMART Korean Noodles Purchase Order with Billing System
    // -------------------------------------------------------------------------
    private static void runProgramming26(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();

        System.out.print("Product Name (e.g., Shin Ramyun, Chapagetti, Neoguri): ");
        String productName = scanner.nextLine().trim();
        System.out.print("Brand: ");
        String brand = scanner.nextLine().trim();
        System.out.print("Price per Pack: ");
        double pricePerPack = readDouble(scanner);
        System.out.print("Quantity: ");
        int quantity = readInt(scanner);

        System.out.print("Packaging Fee: ");
        double packagingFee = readDouble(scanner);
        System.out.print("Delivery Fee: ");
        double deliveryFee = readDouble(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Cash Payment: ");
        double cashPayment = readDouble(scanner);

        double totalProductCost = pricePerPack * quantity;
        double subtotal = totalProductCost + packagingFee + deliveryFee;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalBill = subtotal - discountAmount;

        boolean hasChange = cashPayment >= totalBill;
        double changeOrBalance = hasChange ? (cashPayment - totalBill) : (totalBill - cashPayment);

        System.out.println("\n******** KMART PURCHASE RECEIPT ********");
        System.out.println("----------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.printf("%-24s %s%n", "Contact Number:", contact);
        System.out.println("----------------------------------------");
        System.out.println("Order Summary");
        System.out.printf("%-24s %s%n", "Product Name:", productName);
        System.out.printf("%-24s %s%n", "Brand:", brand);
        System.out.printf("%-24s %12.2f%n", "Price per Pack:", pricePerPack);
        System.out.printf("%-24s %d%n", "Quantity:", quantity);
        System.out.printf("%-24s %12.2f%n", "Total Product Cost:", totalProductCost);
        System.out.println("----------------------------------------");
        System.out.println("Charges");
        System.out.printf("%-24s %12.2f%n", "Packaging Fee:", packagingFee);
        System.out.printf("%-24s %12.2f%n", "Delivery Fee:", deliveryFee);
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Bill:", totalBill);
        System.out.printf("%-24s %12.2f%n", "Cash Payment:", cashPayment);
        System.out.printf("%-24s %12.2f%n", hasChange ? "Change:" : "Remaining Balance:", changeOrBalance);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Programming 27: Car and Motor Parking Reservation and Billing System
    // -------------------------------------------------------------------------
    private static void runProgramming27(Scanner scanner) {
        System.out.print("Customer Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Customer ID: ");
        String id = scanner.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = scanner.nextLine().trim();

        System.out.print("Vehicle Type (Car or Motorcycle): ");
        String vehicleType = scanner.nextLine().trim();
        System.out.print("Plate Number: ");
        String plateNumber = scanner.nextLine().trim();

        System.out.print("Entry Time (HH:MM): ");
        String entryStr = scanner.nextLine().trim();
        System.out.print("Exit Time (HH:MM): ");
        String exitStr = scanner.nextLine().trim();
        System.out.print("Hourly Rate: ");
        double hourlyRate = readDouble(scanner);
        System.out.print("Reservation Fee: ");
        double reservationFee = readDouble(scanner);

        System.out.print("Overnight Fee: ");
        double overnightFee = readDouble(scanner);
        System.out.print("Penalty Fee: ");
        double penaltyFee = readDouble(scanner);

        System.out.print("Discount (%): ");
        double discountPercent = readDouble(scanner);
        System.out.print("Cash Payment: ");
        double cashPayment = readDouble(scanner);

        double totalHours = computeParkingHours(entryStr, exitStr);
        double parkingFee = totalHours * hourlyRate;
        double subtotal = parkingFee + reservationFee + overnightFee + penaltyFee;
        double discountAmount = subtotal * (discountPercent / 100.0);
        double totalBill = subtotal - discountAmount;

        boolean hasChange = cashPayment >= totalBill;
        double changeOrBalance = hasChange ? (cashPayment - totalBill) : (totalBill - cashPayment);

        System.out.println("\n******** PARKING RECEIPT ********");
        System.out.println("----------------------------------------");
        System.out.println("Customer Details");
        System.out.printf("%-24s %s%n", "Name:", name);
        System.out.printf("%-24s %s%n", "Customer ID:", id);
        System.out.printf("%-24s %s%n", "Contact Number:", contact);
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Details");
        System.out.printf("%-24s %s%n", "Vehicle Type:", vehicleType);
        System.out.printf("%-24s %s%n", "Plate Number:", plateNumber);
        System.out.println("----------------------------------------");
        System.out.println("Parking Summary");
        System.out.printf("%-24s %s%n", "Entry Time:", entryStr);
        System.out.printf("%-24s %s%n", "Exit Time:", exitStr);
        System.out.printf("%-24s %.2f%n", "Total Hours:", totalHours);
        System.out.printf("%-24s %12.2f%n", "Hourly Rate:", hourlyRate);
        System.out.printf("%-24s %12.2f%n", "Parking Fee:", parkingFee);
        System.out.println("----------------------------------------");
        System.out.println("Charges Breakdown");
        System.out.printf("%-24s %12.2f%n", "Reservation Fee:", reservationFee);
        System.out.printf("%-24s %12.2f%n", "Overnight Fee:", overnightFee);
        System.out.printf("%-24s %12.2f%n", "Penalty Fee:", penaltyFee);
        System.out.printf("%-24s %12.2f%n", "Subtotal:", subtotal);
        System.out.println("----------------------------------------");
        System.out.println("Payment Summary");
        System.out.printf("%-24s %11.2f%%%n", "Discount (%):", discountPercent);
        System.out.printf("%-24s %12.2f%n", "Discount Amount:", discountAmount);
        System.out.printf("%-24s %12.2f%n", "Total Bill:", totalBill);
        System.out.printf("%-24s %12.2f%n", "Cash Payment:", cashPayment);
        System.out.printf("%-24s %12.2f%n", hasChange ? "Change:" : "Remaining Balance:", changeOrBalance);
        System.out.println("========================================");
    }

    // -------------------------------------------------------------------------
    // Helper Methods
    // -------------------------------------------------------------------------
    private static double computeParkingHours(String entryStr, String exitStr) {
        LocalTime entry = LocalTime.parse(entryStr, TIME_FMT);
        LocalTime exit = LocalTime.parse(exitStr, TIME_FMT);
        long minutes = Duration.between(entry, exit).toMinutes();
        if (minutes < 0) {
            minutes += 24 * 60; // Handles overnight crossing midnight if exit is earlier on clock
        }
        return minutes / 60.0;
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    private static double readDouble(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid numeric value: ");
            }
        }
    }
}