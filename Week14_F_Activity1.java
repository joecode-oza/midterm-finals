
package week14_f_activity1;

import java.util.Scanner;

public class Week14_F_Activity1 {
    static Scanner sharedScanner = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n==========================================");
            System.out.println("     WEEK 14 ACTIVITY 1 - ALL PROGRAMS    ");
            System.out.println("==========================================");
            System.out.println("[1]  Activity 1  - Student Exam Summary");
            System.out.println("[2]  Activity 2  - Stock & Reorder Calculator");
            System.out.println("[3]  Activity 3  - Branch Sales Matrix");
            System.out.println("[4]  Activity 4  - Single Seat Booking");
            System.out.println("[5]  Activity 5  - Temperature Sensor Monitor");
            System.out.println("[6]  Activity 6  - Point of Sale (POS) Cart");
            System.out.println("[7]  Activity 7  - Warehouse Stock Transfer");
            System.out.println("[8]  Activity 8  - Student Ranking & Qualification");
            System.out.println("[9]  Activity 9  - Group Seat Booking");
            System.out.println("[10] Activity 10 - 7-Day Inventory & Revenue");
            System.out.println("[0]  Exit");
            System.out.println("==========================================");
            choice = readMenuInt("Select an activity (0-10): ", 0, 10);
            System.out.println();

            switch (choice) {
                case 1 -> runActivity1();
                case 2 -> runActivity2();
                case 3 -> runActivity3();
                case 4 -> runActivity4();
                case 5 -> runActivity5();
                case 6 -> runActivity6();
                case 7 -> runActivity7();
                case 8 -> runActivity8();
                case 9 -> runActivity9();
                case 10 -> runActivity10();
                case 0 -> System.out.println("Exiting program. Goodbye!");
            }
        } while (choice != 0);

        sharedScanner.close();
    }

    static int readMenuInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            if (sharedScanner.hasNextInt()) {
                int value = sharedScanner.nextInt();
                if (value >= min && value <= max) return value;
                System.out.println("Invalid input. Enter a value from " + min + " to " + max + ".");
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sharedScanner.next();
            }
        }
    }

    static void runActivity1() {
        int numStudents = 0;

        while (true) {
            System.out.print("Enter the total number of students: ");
            if (sharedScanner.hasNextInt()) {
                numStudents = sharedScanner.nextInt();
                if (numStudents >= 1) {
                    break;
                } else {
                    System.out.println("Invalid class size. Must be at least 1 student.");
                }
            } else {
                System.out.println("Invalid input. Please enter a whole number.");
                sharedScanner.next();
            }
        }

        int[] scores = new int[numStudents];

        for (int i = 0; i < numStudents; i++) {
            while (true) {
                System.out.print("Enter score for Student #" + (i + 1) + ": ");
                if (sharedScanner.hasNextInt()) {
                    int score = sharedScanner.nextInt();
                    if (score >= 0 && score <= 100) {
                        scores[i] = score;
                        break;
                    } else {
                        System.out.println("Invalid score! Rejecting " + score + ". Please request another value between 0 and 100.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a whole number.");
                    sharedScanner.next();
                }
            }
        }

        int totalSum = 0;
        int highestScore = scores[0];
        int lowestScore = scores[0];
        int passingCount = 0;
        int failingCount = 0;

        for (int i = 0; i < numStudents; i++) {
            int currentScore = scores[i];
            totalSum += currentScore;

            if (currentScore > highestScore) highestScore = currentScore;
            if (currentScore < lowestScore) lowestScore = currentScore;

            if (currentScore >= 75) passingCount++;
            else failingCount++;
        }

        double average = (double) totalSum / numStudents;

        System.out.println("\nExam Summary:");
        System.out.printf("Average Score: %.2f\n", average);
        System.out.println("Highest Score: " + highestScore);
        System.out.println("Lowest Score:  " + lowestScore);
        System.out.println("Passing Scores: " + passingCount);
        System.out.println("Failing Scores:  " + failingCount);

        System.out.print("Student(s) with the highest score: ");
        boolean first = true;
        for (int i = 0; i < numStudents; i++) {
            if (scores[i] == highestScore) {
                if (!first) System.out.print(", ");
                System.out.print("#" + (i + 1));
                first = false;
            }
        }
        System.out.println();
    }

    static void runActivity2() {
        String[] names = {"Notebook", "Pen", "Folder", "USB"};
        int[] stock = new int[4];
        int[] reorder = {5, 10, 5, 2};
        int[] target = {20, 30, 20, 10};

        int totalStock = 0;
        int totalSuggestedOrder = 0;

        for (int i = 0; i < names.length; i++) {
            stock[i] = readMenuInt(names[i] + " stock: ", 0, 10000);
            totalStock += stock[i];
        }
        System.out.println();

        StringBuilder resultLines = new StringBuilder();
        for (int i = 0; i < names.length; i++) {
            int suggestedOrder = 0;
            if (stock[i] <= reorder[i]) {
                suggestedOrder = target[i] - stock[i];
                totalSuggestedOrder += suggestedOrder;
            }
            resultLines.append(String.format("%s: stock = %d  |  order = %d%n", names[i], stock[i], suggestedOrder));
        }

        System.out.print(resultLines.toString());
        System.out.println();
        System.out.println("Total stock: " + totalStock);
        System.out.println("Total suggested order: " + totalSuggestedOrder);
    }

    static void runActivity3() {
        int[][] sales = new int[3][5];
        int[] branchTotals = new int[3];
        int[] dayTotals = new int[5];
        int grandTotal = 0;

        System.out.println("BRANCH SALES MATRIX");
        for (int branch = 0; branch < 3; branch++) {
            System.out.println("\nBranch " + (branch + 1));
            for (int day = 0; day < 5; day++) {
                sales[branch][day] = readMenuInt("Enter sales for day " + (day + 1) + ": ", 0, 1000000);
                branchTotals[branch] += sales[branch][day];
                dayTotals[day] += sales[branch][day];
                grandTotal += sales[branch][day];
            }
        }

        int highestBranchTotal = branchTotals[0];
        for (int branch = 1; branch < 3; branch++) {
            if (branchTotals[branch] > highestBranchTotal) highestBranchTotal = branchTotals[branch];
        }

        System.out.println("\nBranch totals:");
        for (int branch = 0; branch < 3; branch++) {
            System.out.println("Branch " + (branch + 1) + ": PHP " + branchTotals[branch]);
        }

        System.out.println("\nDay totals:");
        for (int day = 0; day < 5; day++) {
            System.out.println("Day " + (day + 1) + ": PHP " + dayTotals[day]);
        }

        System.out.println("\nHighest branch total: PHP " + highestBranchTotal);
        System.out.print("Branch(es) tied for highest: ");
        for (int branch = 0; branch < 3; branch++) {
            if (branchTotals[branch] == highestBranchTotal) System.out.print("Branch " + (branch + 1) + " ");
        }
        System.out.println();
        System.out.println("Grand total sales: PHP " + grandTotal);
    }

    static void runActivity4() {
        final int ROWS = 4;
        final int COLS = 5;
        int[][] seats = new int[ROWS][COLS];
        int choice;

        do {
            System.out.println("[1] Book \n[2] Cancel \n[3] Display \n[0] Exit");
            System.out.print("Choice: ");
            choice = sharedScanner.nextInt();

            if (choice == 1 || choice == 2) {
                System.out.print("Row: ");
                int row = sharedScanner.nextInt();
                System.out.print("Column: ");
                int col = sharedScanner.nextInt();

                if (row < 1 || row > ROWS || col < 1 || col > COLS) {
                    System.out.println("Invalid seat. Row must be 1-" + ROWS
                            + " and column 1-" + COLS + ".");
                } else {
                    int r = row - 1;
                    int c = col - 1;
                    if (choice == 1) {
                        if (seats[r][c] == 1) {
                            System.out.println("Seat already booked.");
                        } else {
                            seats[r][c] = 1;
                        }
                    } else {
                        if (seats[r][c] == 0) {
                            System.out.println("Seat is already empty; nothing to cancel.");
                        } else {
                            seats[r][c] = 0;
                        }
                    }
                }
                reportSeats(seats, ROWS, COLS, "Available: ");
            } else if (choice == 3) {
                reportSeats(seats, ROWS, COLS, "Available: ");
            } else if (choice != 0) {
                System.out.println("Invalid choice. Enter 1, 2, 3 or 0.");
            }
        } while (choice != 0);
    }
    static void reportSeats(int[][] seats, int rows, int cols, String label) {
        int available = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(seats[i][j] + (j < cols - 1 ? " " : ""));
                if (seats[i][j] == 0) available++;
            }
            System.out.println();
        }
        System.out.println(label + available);
    }

    static void runActivity5() {
        final int SENSORS = 3;
        final int PERIODS = 4;
        final int MIN_TEMP = -20;
        final int MAX_TEMP = 60;
        final int ALERT_LIMIT = 35;
        int[][] temperatures = new int[SENSORS][PERIODS];
        double[] averages = new double[SENSORS];
        for (int s = 0; s < SENSORS; s++) {
            int sum = 0;
            for (int p = 0; p < PERIODS; p++) {
                int value;
                while (true) {
                    System.out.print("Sensor " + (s + 1) + " period " + (p + 1) + ": ");
                    value = sharedScanner.nextInt();
                    if (value >= MIN_TEMP && value <= MAX_TEMP) {
                        break;
                    }
                    System.out.println("Invalid reading. Enter a value from "
                            + MIN_TEMP + " to " + MAX_TEMP + ".");
                }
                temperatures[s][p] = value;
                sum += value;
            }
            averages[s] = (double) sum / PERIODS;
            System.out.printf("Sensor %d average: %.2f%n", s + 1, averages[s]);
        }
        int max = temperatures[0][0];
        for (int s = 0; s < SENSORS; s++)
        for (int p = 0; p < PERIODS; p++)
        if (temperatures[s][p] > max) max = temperatures[s][p];
        System.out.println("Maximum temperature: " + max);
        boolean anyAlert = false;
        for (int s = 0; s < SENSORS; s++) {
            for (int p = 0; p < PERIODS; p++) {
                if (temperatures[s][p] > ALERT_LIMIT) {
                    System.out.println("ALERT sensor " + (s + 1) + " period " + (p + 1)
                            + " temperature " + temperatures[s][p]);
                    anyAlert = true;
                }
            }
        }
        if (!anyAlert) {
            System.out.println("No alerts.");
        }
        for (int s = 0; s < SENSORS; s++)
        for (int p = 0; p < PERIODS; p++)
        if (temperatures[s][p] == max)
        System.out.println("Maximum at sensor " + (s + 1) + " period " + (p + 1));
    }

    static void runActivity6() {
        final int PRODUCTS = 4;
        final int DISCOUNT_THRESHOLD = 100000;
        String[] names = {"USB", "Notebook", "Pen", "Folder"};
        int[] prices = {350, 200, 20, 15};
        int[] stock = {10, 10, 20, 20};
        int[] cart = new int[PRODUCTS];
        boolean saleOpen = true;
        while (saleOpen) {
            for (int i = 0; i < PRODUCTS; i++) {
                System.out.println((i + 1) + " " + names[i] + " PHP " + prices[i]
                        + " stock=" + stock[i] + " cart=" + cart[i]);
            }
            System.out.println("1 Add 2 Remove 3 View 4 Pay 0 Cancel");
            System.out.print("Choice: ");
            int choice = sharedScanner.nextInt();
            if (choice == 1 || choice == 2) {
                System.out.print("Product number: ");
                int number = sharedScanner.nextInt();
                System.out.print("Quantity: ");
                int qty = sharedScanner.nextInt();
                if (number < 1 || number > PRODUCTS) {
                    System.out.println("Invalid product number. Enter 1-" + PRODUCTS + ".");
                } else if (qty < 1) {
                    System.out.println("Quantity must be at least 1.");
                } else {
                    int i = number - 1;
                    if (choice == 1) {
                        int available = stock[i] - cart[i];
                        if (qty > available) {
                            System.out.println("Not enough stock. Only " + available + " more available.");
                        } else {
                            cart[i] += qty;
                        }
                    } else {
                        if (qty > cart[i]) {
                            System.out.println("Cannot remove " + qty + ". Cart has only " + cart[i] + ".");
                        } else {
                            cart[i] -= qty;
                        }
                    }
                }
            } else if (choice == 3) {
                boolean empty = true;
                for (int i = 0; i < PRODUCTS; i++) {
                    if (cart[i] > 0) {
                        System.out.println(names[i] + " x " + cart[i]
                                + " = PHP " + formatMoney(prices[i] * cart[i] * 100));
                        empty = false;
                    }
                }
                if (empty) {
                    System.out.println("Cart is empty.");
                } else {
                    System.out.println("Subtotal PHP " + formatMoney(calcSubtotal(prices, cart, PRODUCTS)));
                }
            } else if (choice == 4) {
                int subtotal = calcSubtotal(prices, cart, PRODUCTS);
                if (subtotal == 0) {
                    System.out.println("Cart is empty. Cannot check out.");
                } else {
                    int discount = subtotal < DISCOUNT_THRESHOLD ? 0 : (subtotal + 5) / 10;
                    int total = subtotal - discount;
                    System.out.println("Subtotal PHP " + formatMoney(subtotal)
                            + " Discount PHP " + formatMoney(discount)
                            + " Total PHP " + formatMoney(total));
                    System.out.print("Cash payment in whole pesos: ");
                    int cash = sharedScanner.nextInt();
                    int paid = cash * 100;
                    if (cash < 0 || paid < total) {
                        System.out.println("Insufficient payment. Cart and stock unchanged.");
                    } else {
                        for (int i = 0; i < PRODUCTS; i++) {
                            stock[i] -= cart[i];
                        }
                        System.out.println("RECEIPT");
                        for (int i = 0; i < PRODUCTS; i++) {
                            if (cart[i] > 0) {
                                System.out.println(names[i] + " x " + cart[i]
                                        + " remaining stock=" + stock[i]);
                            }
                        }
                        System.out.println("Paid PHP " + formatMoney(paid)
                                + " Change PHP " + formatMoney(paid - total));
                        saleOpen = false;
                    }
                }
            } else if (choice == 0) {
                System.out.println("Sale cancelled. Stock unchanged.");
                saleOpen = false;
            } else {
                System.out.println("Invalid choice. Enter 1, 2, 3, 4 or 0.");
            }
        }
    }
    static String formatMoney(int centavos) {
        return centavos / 100 + "." + String.format("%02d", centavos % 100);
    }
    static int calcSubtotal(int[] prices, int[] cart, int products) {
        int sum = 0;
        for (int i = 0; i < products; i++) {
            sum += prices[i] * cart[i] * 100;
        }
        return sum;
    }

    static void runActivity7() {
        final int WAREHOUSES = 3;
        final int PRODUCTS = 4;
        final int MAX_HISTORY = 50;
        final int CAPACITY = 1000;
        int[][] stock = {
            {20, 30, 40, 50},
            {15, 25, 35, 45},
            {10, 20, 30, 40}
        };
        int[][] history = new int[MAX_HISTORY][4];
        int historyCount = 0;
        final int expectedTotal = calcTotalWarehouseStock(stock, WAREHOUSES, PRODUCTS);
        int choice;
        do {
            System.out.println("1 Transfer 2 Stock 3 History 0 Exit");
            System.out.print("Choice: ");
            choice = sharedScanner.nextInt();
            if (choice == 1) {
                System.out.print("Source warehouse: ");
                int src = sharedScanner.nextInt();
                System.out.print("Destination warehouse: ");
                int dst = sharedScanner.nextInt();
                System.out.print("Product: ");
                int prod = sharedScanner.nextInt();
                System.out.print("Quantity: ");
                int qty = sharedScanner.nextInt();
                if (src < 1 || src > WAREHOUSES || dst < 1 || dst > WAREHOUSES) {
                    System.out.println("Transfer rejected: warehouse must be 1-" + WAREHOUSES + ".");
                } else if (prod < 1 || prod > PRODUCTS) {
                    System.out.println("Transfer rejected: product must be 1-" + PRODUCTS + ".");
                } else if (qty < 1) {
                    System.out.println("Transfer rejected: quantity must be at least 1.");
                } else if (src == dst) {
                    System.out.println("Transfer rejected: source and destination must differ.");
                } else if (qty > stock[src - 1][prod - 1]) {
                    System.out.println("Transfer rejected: source has only "
                            + stock[src - 1][prod - 1] + ".");
                } else if (calcSingleWarehouseTotal(stock, dst - 1, PRODUCTS) + qty > CAPACITY) {
                    System.out.println("Transfer rejected: destination capacity "
                            + CAPACITY + " exceeded.");
                } else if (historyCount >= MAX_HISTORY) {
                    System.out.println("Transfer rejected: history is full.");
                } else {
                    stock[src - 1][prod - 1] -= qty;
                    stock[dst - 1][prod - 1] += qty;
                    history[historyCount][0] = src;
                    history[historyCount][1] = dst;
                    history[historyCount][2] = prod;
                    history[historyCount][3] = qty;
                    historyCount++;
                    System.out.println("Transfer recorded.");
                }
                int total = calcTotalWarehouseStock(stock, WAREHOUSES, PRODUCTS);
                System.out.println("Stock conserved: " + (total == expectedTotal) + " total=" + total);
            } else if (choice == 2) {
                for (int w = 0; w < WAREHOUSES; w++) {
                    System.out.print("Warehouse " + (w + 1) + ":");
                    for (int p = 0; p < PRODUCTS; p++) System.out.print(" " + stock[w][p]);
                    System.out.println();
                }
                for (int p = 0; p < PRODUCTS; p++) {
                    int sum = 0;
                    for (int w = 0; w < WAREHOUSES; w++) sum += stock[w][p];
                    System.out.println("Product " + (p + 1) + " total=" + sum);
                }
                int total = calcTotalWarehouseStock(stock, WAREHOUSES, PRODUCTS);
                System.out.println("Stock conserved: " + (total == expectedTotal) + " total=" + total);
            } else if (choice == 3) {
                if (historyCount == 0) {
                    System.out.println("No transfers recorded.");
                } else {
                    for (int i = 0; i < historyCount; i++) {
                        System.out.println((i + 1) + " from=" + history[i][0] + " to=" + history[i][1]
                                + " product=" + history[i][2] + " quantity=" + history[i][3]);
                    }
                }
                int total = calcTotalWarehouseStock(stock, WAREHOUSES, PRODUCTS);
                System.out.println("Stock conserved: " + (total == expectedTotal) + " total=" + total);
            } else if (choice != 0) {
                System.out.println("Invalid choice. Enter 1, 2, 3 or 0.");
            }
        } while (choice != 0);
    }
    static int calcTotalWarehouseStock(int[][] stock, int warehouses, int products) {
        int total = 0;
        for (int w = 0; w < warehouses; w++)
        for (int p = 0; p < products; p++)
        total += stock[w][p];
        return total;
    }
    static int calcSingleWarehouseTotal(int[][] stock, int w, int products) {
        int total = 0;
        for (int p = 0; p < products; p++) total += stock[w][p];
        return total;
    }

    static void runActivity8() {
        final int SUBJECTS = 4;
        final int MIN_STUDENTS = 2;
        final int MAX_STUDENTS = 10;
        final double PASS_AVERAGE = 75.0;
        final int PASS_SCORE = 60;
        int n;
        while (true) {
            System.out.print("Students: ");
            n = sharedScanner.nextInt();
            if (n >= MIN_STUDENTS && n <= MAX_STUDENTS) break;
            System.out.println("Invalid. Enter " + MIN_STUDENTS + " to " + MAX_STUDENTS + ".");
        }
        int[][] marks = new int[n][SUBJECTS];
        double[] average = new double[n];
        boolean[] qualified = new boolean[n];
        int[] order = new int[n];
        int[] rank = new int[n];
        for (int s = 0; s < n; s++) {
            int sum = 0;
            boolean allAtLeast60 = true;
            for (int j = 0; j < SUBJECTS; j++) {
                int score;
                while (true) {
                    System.out.print("Student " + (s + 1) + " subject " + (j + 1) + ": ");
                    score = sharedScanner.nextInt();
                    if (score >= 0 && score <= 100) break;
                    System.out.println("Invalid score. Enter 0 to 100.");
                }
                marks[s][j] = score;
                sum += score;
                if (score < PASS_SCORE) allAtLeast60 = false;
            }
            average[s] = (double) sum / SUBJECTS;
            qualified[s] = average[s] >= PASS_AVERAGE && allAtLeast60;
            order[s] = s;
        }
        for (int i = 1; i < n; i++) {
            int key = order[i];
            int k = i - 1;
            while (k >= 0 && average[order[k]] < average[key]) {
                order[k + 1] = order[k];
                k--;
            }
            order[k + 1] = key;
        }
        for (int pos = 0; pos < n; pos++) {
            if (pos > 0 && average[order[pos]] == average[order[pos - 1]]) {
                rank[order[pos]] = rank[order[pos - 1]];
            } else {
                rank[order[pos]] = pos + 1;
            }
        }
        for (int pos = 0; pos < n; pos++) {
            int s = order[pos];
            System.out.printf("Rank %d Student %d Average %.2f %s%n",
                    rank[s], s + 1, average[s],
                    qualified[s] ? "Qualified" : "Not Qualified");
        }
        int[] subjectSum = new int[SUBJECTS];
        for (int j = 0; j < SUBJECTS; j++) {
            for (int s = 0; s < n; s++) subjectSum[j] += marks[s][j];
            System.out.printf("Subject %d average %.2f%n", j + 1, (double) subjectSum[j] / n);
        }
        int lowestSum = subjectSum[0];
        for (int j = 1; j < SUBJECTS; j++)
        if (subjectSum[j] < lowestSum) lowestSum = subjectSum[j];
        int tied = 0;
        StringBuilder list = new StringBuilder();
        for (int j = 0; j < SUBJECTS; j++) {
            if (subjectSum[j] == lowestSum) {
                tied++;
                list.append(" ").append(j + 1);
            }
        }
        System.out.println("Lowest average subject" + (tied > 1 ? "s" : "") + ":" + list);
    }

    static void runActivity9() {
        final int ROWS = 5;
        final int COLS = 8;
        int[][] seats = new int[ROWS][COLS];
        int nextId = 1;
        int choice;
        do {
            System.out.println("1 Book group 2 Cancel ID 3 Display 0 Exit");
            System.out.print("Choice: ");
            choice = sharedScanner.nextInt();
            if (choice == 1) {
                System.out.print("Group size: ");
                int size = sharedScanner.nextInt();
                if (size < 1 || size > COLS) {
                    System.out.println("Invalid group size. Enter 1 to " + COLS + ".");
                } else {
                    int[] block = findSeatBlock(seats, ROWS, COLS, size);
                    if (block == null) {
                        System.out.println("No block of " + size + " consecutive seats in one row. Nothing changed.");
                    } else {
                        int r = block[0];
                        int start = block[1];
                        for (int k = 0; k < size; k++) {
                            seats[r][start + k] = nextId;
                        }
                        System.out.println("Booking " + nextId + " row " + (r + 1)
                                + " seats " + (start + 1) + " to " + (start + size));
                        nextId++;
                    }
                }
                reportSeats(seats, ROWS, COLS, "Available seats: ");
            } else if (choice == 2) {
                System.out.print("Booking ID: ");
                int id = sharedScanner.nextInt();
                if (id < 1 || id >= nextId) {
                    System.out.println("Unknown booking ID.");
                } else {
                    int cancelled = 0;
                    for (int r = 0; r < ROWS; r++) {
                        for (int c = 0; c < COLS; c++) {
                            if (seats[r][c] == id) {
                                seats[r][c] = 0;
                                cancelled++;
                            }
                        }
                    }
                    if (cancelled == 0) {
                        System.out.println("Booking " + id + " was already cancelled.");
                    } else {
                        System.out.println("Cancelled seats: " + cancelled);
                    }
                }
                reportSeats(seats, ROWS, COLS, "Available seats: ");
            } else if (choice == 3) {
                reportSeats(seats, ROWS, COLS, "Available seats: ");
            } else if (choice != 0) {
                System.out.println("Invalid choice. Enter 1, 2, 3 or 0.");
            }
        } while (choice != 0);
    }
    static int[] findSeatBlock(int[][] seats, int rows, int cols, int size) {
        for (int r = 0; r < rows; r++) {
            for (int start = 0; start + size <= cols; start++) {
                boolean free = true;
                for (int k = 0; k < size; k++) {
                    if (seats[r][start + k] != 0) {
                        free = false;
                        break;
                    }
                }
                if (free) return new int[]{r, start};
            }
        }
        return null;
    }

    static void runActivity10() {
        final int PRODUCTS = 3;
        final int DAYS = 7;
        final int MAX_INPUT = 1000;
        int[][] received = new int[PRODUCTS][DAYS];
        int[][] demand = new int[PRODUCTS][DAYS];
        int[][] sold = new int[PRODUCTS][DAYS];
        int[][] closing = new int[PRODUCTS][DAYS];
        int[] stock = {10, 15, 20};
        int[] opening = {10, 15, 20};
        int[] reorder = {5, 5, 5};
        int[] price = {100, 50, 25};
        int[][] lost = new int[PRODUCTS][DAYS];
        for (int d = 0; d < DAYS; d++) {
            for (int p = 0; p < PRODUCTS; p++) {
                System.out.println("Day " + (d + 1) + " product " + (p + 1));
                received[p][d] = readMenuInt("Delivery: ", 0, MAX_INPUT);
                demand[p][d] = readMenuInt("Demand: ", 0, MAX_INPUT);
                int available = stock[p] + received[p][d];
                sold[p][d] = Math.min(demand[p][d], available);
                lost[p][d] = demand[p][d] - sold[p][d];
                closing[p][d] = available - sold[p][d];
                stock[p] = closing[p][d];
                System.out.println("Sold=" + sold[p][d] + " Lost=" + lost[p][d]
                        + " Closing=" + closing[p][d]);
            }
        }
        for (int p = 0; p < PRODUCTS; p++) {
            int totalSold = 0, totalLost = 0, totalReceived = 0;
            for (int d = 0; d < DAYS; d++) {
                totalSold += sold[p][d];
                totalLost += lost[p][d];
                totalReceived += received[p][d];
            }
            int revenue = totalSold * price[p];
            boolean balanced = opening[p] + totalReceived - totalSold == closing[p][DAYS - 1]
                    && closing[p][DAYS - 1] == stock[p];
            System.out.println("Product " + (p + 1) + " sold=" + totalSold
                    + " lost=" + totalLost + " revenue PHP " + revenue
                    + " final=" + stock[p] + " balanced=" + balanced);
            if (stock[p] <= reorder[p]) {
                System.out.println("LOW STOCK product " + (p + 1));
            }
        }
        int[] dayRevenue = new int[DAYS];
        int best = 0;
        for (int d = 0; d < DAYS; d++) {
            for (int p = 0; p < PRODUCTS; p++) {
                dayRevenue[d] += sold[p][d] * price[p];
            }
            System.out.println("Day " + (d + 1) + " revenue PHP " + dayRevenue[d]);
            if (dayRevenue[d] > best) best = dayRevenue[d];
        }
        System.out.print("Highest revenue PHP " + best + " on day(s):");
        for (int d = 0; d < DAYS; d++) {
            if (dayRevenue[d] == best) System.out.print(" " + (d + 1));
        }
        System.out.println();
    }
}