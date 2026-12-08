
package midtermlabactivities3;

import java.math.BigInteger;
import java.util.Scanner;

public class MidtermLabActivities3 {

    static final Scanner sc = new Scanner(System.in);

    // =====================================================================
    // MAIN MENU
    // =====================================================================
    public static void main(String[] args) {
        while (true) {
            printMenu();
            int choice = readRange("Choose a program (0 to exit): ", 0, 31);
            if (choice == 0) {
                System.out.println("Goodbye!");
                break;
            }
            System.out.println();
            switch (choice) {
                case 1:  act1();  break;
                case 2:  act2();  break;
                case 3:  act3();  break;
                case 4:  act4();  break;
                case 5:  act5();  break;
                case 6:  act6();  break;
                case 7:  act7();  break;
                case 8:  act8();  break;
                case 9:  act9();  break;
                case 10: act10(); break;
                case 11: act11(); break;
                case 12: act12(); break;
                case 13: act13(); break;
                case 14: act14(); break;
                case 15: act15(); break;
                case 16: act16(); break;
                case 17: act17(); break;
                case 18: act18(); break;
                case 19: act19(); break;
                case 20: act20(); break;
                case 21: act21(); break;
                case 22: act22(); break;
                case 23: act23(); break;
                case 24: act24(); break;
                case 25: act25(); break;
                case 26: act26(); break;
                case 27: act27(); break;
                case 28: act28(); break;
                case 29: act29(); break;
                case 30: act30(); break;
                case 31: act31(); break;
            }
            readLine("\nPress Enter to return to the menu...");
        }
    }

    static void printMenu() {
        System.out.println("\n==================== MIDTERM ACTIVITIES ====================");
        System.out.println(" 1. Vowel or Consonant            17. Sum of squares 1..n");
        System.out.println(" 2. Numeric date to full date     18. Sum of 1..n");
        System.out.println(" 3. Temperature (ICE/WATER/STEAM) 19. Reverse a number");
        System.out.println(" 4. Aircraft: military/civilian   20. Sum of powers 1^1..n^n");
        System.out.println(" 5. Ship class                    21. Right-angle triangle (*)");
        System.out.println(" 6. Earthquake (Richter scale)    22. Floyd's triangle (1/0)");
        System.out.println(" 7. Number to words (max 3000)    23. Odd-row pyramid (*)");
        System.out.println(" 8. Number to Roman (max 3000)    24. Pyramid of repeated numbers");
        System.out.println(" 9. Tuition fee computation       25. Pyramid (*)");
        System.out.println("10. Percentile to grade           26. Pyramid, numbers increasing");
        System.out.println("11. Sequence and squares          27. Right triangle, increasing no.");
        System.out.println("12. Sequence 1,5,2,4,3,3,...      28. Right triangle, repeated no.");
        System.out.println("13. Sequence 5,1,4,2,3,3,...      29. Right triangle 1, 1 2, 1 2 3");
        System.out.println("14. Factorial (i++)               30. Diamond (*)");
        System.out.println("15. Fibonacci                     31. Palindromic number pyramid");
        System.out.println("16. Power (base ^ exponent)        0. Exit");
        System.out.println("=============================================================");
    }

    // =====================================================================
    // INPUT HELPERS
    // =====================================================================
    static String readLine(String prompt) {
        System.out.print(prompt);
        if (!sc.hasNextLine()) {
            System.exit(0);
        }
        return sc.nextLine().trim();
    }

    static int readInt(String prompt) {
        while (true) {
            String s = readLine(prompt).replace(",", "");
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            String s = readLine(prompt).replace(",", "");
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static int readRange(String prompt, int lo, int hi) {
        while (true) {
            int n = readInt(prompt);
            if (n >= lo && n <= hi) {
                return n;
            }
            System.out.println("Please enter a value from " + lo + " to " + hi + ".");
        }
    }

    static char readChar(String prompt) {
        while (true) {
            String s = readLine(prompt);
            if (!s.isEmpty()) {
                return s.charAt(0);
            }
        }
    }

    /** Solution picker for the if/else vs switch problems. */
    static int pickConditional() {
        System.out.println("Solution: 1 - ladderized if/else if/else   2 - switch/case");
        return readRange("Choose solution (1-2): ", 1, 2);
    }

    /** Solution picker for the three-loop problems. */
    static int pickLoop() {
        System.out.println("Solution: 1 - for loop   2 - while loop   3 - do-while loop");
        return readRange("Choose solution (1-3): ", 1, 3);
    }

    // =====================================================================
    // ACTIVITIES 1-10: CONDITIONALS
    // =====================================================================

    // 1. Vowel or consonant
    static void act1() {
        System.out.println("--- Activity 1: Vowel or Consonant ---");
        char c = readChar("Enter a letter: ");
        if (!Character.isLetter(c)) {
            System.out.println("That is not a letter.");
            return;
        }
        char u = Character.toUpperCase(c);
        String result;
        if (pickConditional() == 1) {
            if (u == 'A') result = "VOWEL";
            else if (u == 'E') result = "VOWEL";
            else if (u == 'I') result = "VOWEL";
            else if (u == 'O') result = "VOWEL";
            else if (u == 'U') result = "VOWEL";
            else result = "CONSONANT";
        } else {
            switch (u) {
                case 'A':
                case 'E':
                case 'I':
                case 'O':
                case 'U':
                    result = "VOWEL";
                    break;
                default:
                    result = "CONSONANT";
            }
        }
        System.out.println(c + " is a " + result);
    }

    // 2. Date in numeric form -> complete form
    static void act2() {
        System.out.println("--- Activity 2: Numeric Date to Complete Form ---");
        String[] parts;
        int month, day, year;
        while (true) {
            parts = readLine("Enter date (month day year, e.g. 2 26 1986): ").split("\\s+");
            try {
                month = Integer.parseInt(parts[0]);
                day = Integer.parseInt(parts[1]);
                year = Integer.parseInt(parts[2]);
                if (month >= 1 && month <= 12 && day >= 1 && day <= 31) {
                    break;
                }
            } catch (Exception e) {
                // fall through to message
            }
            System.out.println("Invalid date. Use three numbers: month day year.");
        }
        String name = "";
        if (pickConditional() == 1) {
            if (month == 1) name = "January";
            else if (month == 2) name = "February";
            else if (month == 3) name = "March";
            else if (month == 4) name = "April";
            else if (month == 5) name = "May";
            else if (month == 6) name = "June";
            else if (month == 7) name = "July";
            else if (month == 8) name = "August";
            else if (month == 9) name = "September";
            else if (month == 10) name = "October";
            else if (month == 11) name = "November";
            else name = "December";
        } else {
            switch (month) {
                case 1:  name = "January";   break;
                case 2:  name = "February";  break;
                case 3:  name = "March";     break;
                case 4:  name = "April";     break;
                case 5:  name = "May";       break;
                case 6:  name = "June";      break;
                case 7:  name = "July";      break;
                case 8:  name = "August";    break;
                case 9:  name = "September"; break;
                case 10: name = "October";   break;
                case 11: name = "November";  break;
                default: name = "December";
            }
        }
        System.out.println(name + " " + day + ", " + year);
    }

    // 3. Temperature
    static void act3() {
        System.out.println("--- Activity 3: Temperature ---");
        double temp = readDouble("Enter temp: ");
        if (temp < 0) {
            System.out.println("ICE");
        } else if (temp <= 100) {
            System.out.println("WATER");
        } else {
            System.out.println("STEAM");
        }
    }

    // 4. Aircraft: military or civilian
    // Rule used: speed > 1100 and length > 52  -> civilian
    //            otherwise speed >= 500         -> military
    //            slower than that               -> "It's a bird"
    static void act4() {
        System.out.println("--- Activity 4: Aircraft Identification ---");
        double speed = readDouble("Enter observed speed (km/h): ");
        double length = readDouble("Enter estimated length (m): ");
        if (speed > 1100 && length > 52) {
            System.out.println("Civilian aircraft");
        } else if (speed >= 500) {
            System.out.println("Military aircraft");
        } else {
            System.out.println("It's a bird");
        }
    }

    // 5. Ship class
    static void act5() {
        System.out.println("--- Activity 5: Ship Class ---");
        char id = readChar("Enter class ID (B, C, D, F): ");
        String result;
        if (pickConditional() == 1) {
            if (id == 'B' || id == 'b') result = "Battleship";
            else if (id == 'C' || id == 'c') result = "Cruiser";
            else if (id == 'D' || id == 'd') result = "Destroyer";
            else if (id == 'F' || id == 'f') result = "Frigate";
            else result = "Unknown class ID";
        } else {
            switch (id) {
                case 'B': case 'b': result = "Battleship"; break;
                case 'C': case 'c': result = "Cruiser";    break;
                case 'D': case 'd': result = "Destroyer";  break;
                case 'F': case 'f': result = "Frigate";    break;
                default:            result = "Unknown class ID";
            }
        }
        System.out.println("Ship class: " + result);
    }

    // 6. Earthquake (Richter)
    static void act6() {
        System.out.println("--- Activity 6: Earthquake Damage ---");
        double n = readDouble("Enter Richter scale value: ");
        if (n < 5.0) {
            System.out.println("Little or no damage");
        } else if (n < 5.5) {
            System.out.println("Some damage");
        } else if (n < 6.5) {
            System.out.println("Serious damage");
        } else if (n < 7.5) {
            System.out.println("Disaster");
        } else {
            System.out.println("Catastrophe");
        }
    }

    // 7. Number to words
    static void act7() {
        System.out.println("--- Activity 7: Number to Words ---");
        int n = readRange("Enter a number (0-3000): ", 0, 3000);
        System.out.println(n == 0 ? "zero" : toWords(n));
    }

    static String toWords(int n) {
        String[] ones = {"", "one", "two", "three", "four", "five", "six", "seven", "eight",
                "nine", "ten", "eleven", "twelve", "thirteen", "fourteen", "fifteen",
                "sixteen", "seventeen", "eighteen", "nineteen"};
        String[] tens = {"", "", "twenty", "thirty", "forty", "fifty", "sixty", "seventy",
                "eighty", "ninety"};
        StringBuilder sb = new StringBuilder();
        if (n >= 1000) {
            sb.append(ones[n / 1000]).append(" thousand ");
            n %= 1000;
        }
        if (n >= 100) {
            sb.append(ones[n / 100]).append(" hundred ");
            n %= 100;
        }
        if (n >= 20) {
            sb.append(tens[n / 10]).append(" ");
            n %= 10;
        }
        if (n > 0) {
            sb.append(ones[n]).append(" ");
        }
        return sb.toString().trim();
    }

    // 8. Number to Roman numerals
    static void act8() {
        System.out.println("--- Activity 8: Number to Roman Numerals ---");
        int n = readRange("Enter a number (1-3000): ", 1, 3000);
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (n >= values[i]) {
                sb.append(symbols[i]);
                n -= values[i];
            }
        }
        System.out.println(sb);
    }

    // 9. Tuition fee (Cash 10% off, Two-installment 5% off, Three-installment 10% interest)
    static void act9() {
        System.out.println("--- Activity 9: Tuition Fee ---");
        double fee = readDouble("Enter tuition fee: ");
        System.out.println("(Press 1 for Cash, 2 for Two-Installment, 3 for Three-Installment)");
        int mode = readRange("Enter mode of payment: ", 1, 3);
        double total;
        switch (mode) {
            case 1:  total = fee - fee * 0.10; break;
            case 2:  total = fee - fee * 0.05; break;
            default: total = fee + fee * 0.10;
        }
        System.out.printf("Your total tuition fee is: %,.2f%n", total);
    }

    // 10. Percentile to grade
    static void act10() {
        System.out.println("--- Activity 10: Percentile to Grade ---");
        int g = readInt("Enter grade (percentile): ");
        String result;
        if (g >= 98 && g <= 100) result = "1.00";
        else if (g >= 95 && g <= 97) result = "1.25";
        else if (g >= 92 && g <= 94) result = "1.50";
        else if (g >= 89 && g <= 91) result = "1.75";
        else if (g >= 85 && g <= 88) result = "2.00";
        else if (g >= 82 && g <= 84) result = "2.25";
        else if (g >= 80 && g <= 81) result = "2.50";
        else if (g >= 77 && g <= 79) result = "2.75";
        else if (g >= 75 && g <= 76) result = "3.00";
        else result = "Out-of-Range";
        System.out.println("Grade equivalent: " + result);
    }

    // =====================================================================
    // ACTIVITIES 11-20: LOOPS
    // =====================================================================

    // 11. Sequence numbers and their squares
    static void act11() {
        System.out.println("--- Activity 11: Sequence Numbers and Squares ---");
        int s = pickLoop();
        System.out.println("Sequence nos.\tSquared");
        if (s == 1) {
            for (int i = 1; i <= 5; i++) {
                System.out.println(i + "\t\t" + (i * i));
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= 5) {
                System.out.println(i + "\t\t" + (i * i));
                i++;
            }
        } else {
            int i = 1;
            do {
                System.out.println(i + "\t\t" + (i * i));
                i++;
            } while (i <= 5);
        }
    }

    // 12. 1, 5, 2, 4, 3, 3, 4, 2, 5, 1,
    static void act12() {
        System.out.println("--- Activity 12: Alternating Sequence ---");
        int s = pickLoop();
        if (s == 1) {
            for (int i = 1; i <= 5; i++) {
                System.out.print(i + ", " + (6 - i) + ", ");
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= 5) {
                System.out.print(i + ", " + (6 - i) + ", ");
                i++;
            }
        } else {
            int i = 1;
            do {
                System.out.print(i + ", " + (6 - i) + ", ");
                i++;
            } while (i <= 5);
        }
        System.out.println();
    }

    // 13. 5, 1, 4, 2, 3, 3, 2, 4, 1, 5,
    static void act13() {
        System.out.println("--- Activity 13: Alternating Sequence (Reverse) ---");
        int s = pickLoop();
        if (s == 1) {
            for (int i = 1; i <= 5; i++) {
                System.out.print((6 - i) + ", " + i + ", ");
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= 5) {
                System.out.print((6 - i) + ", " + i + ", ");
                i++;
            }
        } else {
            int i = 1;
            do {
                System.out.print((6 - i) + ", " + i + ", ");
                i++;
            } while (i <= 5);
        }
        System.out.println();
    }

    // 14. Factorial using i++
    static void act14() {
        System.out.println("--- Activity 14: Factorial ---");
        int n = readRange("Enter a no.: ", 0, 1000);
        int s = pickLoop();
        BigInteger f = BigInteger.ONE;
        if (s == 1) {
            for (int i = 1; i <= n; i++) {
                f = f.multiply(BigInteger.valueOf(i));
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= n) {
                f = f.multiply(BigInteger.valueOf(i));
                i++;
            }
        } else {
            int i = 1;
            do {
                f = f.multiply(BigInteger.valueOf(i)); // for n = 0 this multiplies by 1 only
                i++;
            } while (i <= n);
        }
        System.out.println("Factorial value : " + f);
        if (n > 1 && n <= 20) {
            StringBuilder expr = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                expr.append(i).append(i < n ? "*" : "");
            }
            System.out.println("( The computation is : " + expr + "=" + f + " )");
        }
    }

    // 15. Fibonacci
    static void act15() {
        System.out.println("--- Activity 15: Fibonacci Series ---");
        int n = readRange("Enter a no. (1-90): ", 1, 90);
        int s = pickLoop();
        long a = 1, b = 1, next;
        System.out.print("Fibonacci series: ");
        if (s == 1) {
            for (int i = 1; i <= n; i++) {
                System.out.print(a + " ");
                next = a + b;
                a = b;
                b = next;
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= n) {
                System.out.print(a + " ");
                next = a + b;
                a = b;
                b = next;
                i++;
            }
        } else {
            int i = 1;
            do {
                System.out.print(a + " ");
                next = a + b;
                a = b;
                b = next;
                i++;
            } while (i <= n);
        }
        System.out.println();
    }

    // 16. Power
    static void act16() {
        System.out.println("--- Activity 16: Power Value ---");
        int base = readInt("Enter base no.: ");
        int exp = readRange("Enter exponent no. (0-1000): ", 0, 1000);
        int s = pickLoop();
        BigInteger b = BigInteger.valueOf(base);
        BigInteger result = BigInteger.ONE;
        if (s == 1) {
            for (int i = 1; i <= exp; i++) {
                result = result.multiply(b);
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= exp) {
                result = result.multiply(b);
                i++;
            }
        } else {
            int i = 1;
            do {
                if (i <= exp) {          // guard so exponent 0 still gives 1
                    result = result.multiply(b);
                }
                i++;
            } while (i <= exp);
        }
        System.out.println("Power value: " + result);
        if (exp >= 1 && exp <= 10) {
            StringBuilder expr = new StringBuilder();
            for (int i = 1; i <= exp; i++) {
                expr.append(base).append(i < exp ? " * " : "");
            }
            System.out.println("( The computation is : " + base + "^" + exp + " = " + expr + " = " + result + " )");
        }
    }

    // 17. Sum of squares 1..n
    static void act17() {
        System.out.println("--- Activity 17: Sum of Squares ---");
        int n = readRange("Enter a number n: ", 1, 1000000);
        int s = pickLoop();
        long sum = 0;
        if (s == 1) {
            for (int i = 1; i <= n; i++) {
                sum += (long) i * i;
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= n) {
                sum += (long) i * i;
                i++;
            }
        } else {
            int i = 1;
            do {
                sum += (long) i * i;
                i++;
            } while (i <= n);
        }
        System.out.println("Sum of squares: " + sum);
    }

    // 18. Sum 1..n
    static void act18() {
        System.out.println("--- Activity 18: Sum of Sequence Numbers ---");
        int n = readRange("Enter a number n: ", 1, 1000000);
        int s = pickLoop();
        long sum = 0;
        if (s == 1) {
            for (int i = 1; i <= n; i++) {
                sum += i;
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= n) {
                sum += i;
                i++;
            }
        } else {
            int i = 1;
            do {
                sum += i;
                i++;
            } while (i <= n);
        }
        System.out.println("Sum: " + sum);
    }

    // 19. Reverse a number
    static void act19() {
        System.out.println("--- Activity 19: Reverse Number ---");
        int n = readRange("Enter a number: ", 0, Integer.MAX_VALUE);
        int s = pickLoop();
        int num = n;
        long rev = 0;
        if (s == 1) {
            for (; num > 0; num /= 10) {
                rev = rev * 10 + num % 10;
            }
        } else if (s == 2) {
            while (num > 0) {
                rev = rev * 10 + num % 10;
                num /= 10;
            }
        } else {
            do {
                rev = rev * 10 + num % 10;
                num /= 10;
            } while (num > 0);
        }
        System.out.println("Reverse number: " + rev);
    }

    // 20. Sum of powers 1^1 + 2^2 + ... + n^n
    static void act20() {
        System.out.println("--- Activity 20: Sum of Powers ---");
        int n = readRange("Enter a number n (1-500): ", 1, 500);
        int s = pickLoop();
        BigInteger sum = BigInteger.ZERO;
        if (s == 1) {
            for (int i = 1; i <= n; i++) {
                sum = sum.add(BigInteger.valueOf(i).pow(i));
            }
        } else if (s == 2) {
            int i = 1;
            while (i <= n) {
                sum = sum.add(BigInteger.valueOf(i).pow(i));
                i++;
            }
        } else {
            int i = 1;
            do {
                sum = sum.add(BigInteger.valueOf(i).pow(i));
                i++;
            } while (i <= n);
        }
        System.out.println("Sum of powers: " + sum);
    }

    // =====================================================================
    // ACTIVITIES 21-31: PATTERNS
    // =====================================================================

    static int readRows() {
        return readRange("Number of rows: ", 1, 100);
    }

    static void spaces(int count) {
        for (int i = 0; i < count; i++) {
            System.out.print(" ");
        }
    }

    // 21. Right-angle triangle with asterisks
    static void act21() {
        System.out.println("--- Activity 21: Right-Angle Triangle ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 22. Floyd's triangle (alternating 1 and 0)
    static void act22() {
        System.out.println("--- Activity 22: Floyd's Triangle ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(((i + j) % 2 == 0 ? 1 : 0) + " ");
            }
            System.out.println();
        }
    }

    // prints one row of the odd-star pyramid
    static void oddStarRow(int n, int i) {
        spaces(2 * (n - i));
        for (int j = 1; j <= 2 * i - 1; j++) {
            System.out.print("* ");
        }
        System.out.println();
    }

    // 23. Pyramid, each row has an odd number of asterisks
    static void act23() {
        System.out.println("--- Activity 23: Odd-Row Pyramid ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            oddStarRow(n, i);
        }
    }

    // 24. Pyramid of repeated numbers (1 / 2 2 / 3 3 3 ...)
    static void act24() {
        System.out.println("--- Activity 24: Pyramid of Repeated Numbers ---");
        int n = readRows();
        int w = String.valueOf(n).length();
        for (int i = 1; i <= n; i++) {
            spaces((n - i) * (w + 1) / 2);
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    // 25. Pyramid with asterisks (* / * * / * * * ...)
    static void act25() {
        System.out.println("--- Activity 25: Pyramid of Asterisks ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            spaces(n - i);
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 26. Pyramid with numbers increasing by 1
    static void act26() {
        System.out.println("--- Activity 26: Pyramid, Numbers Increasing ---");
        int n = readRows();
        int w = String.valueOf(n * (n + 1) / 2).length();
        int num = 1;
        for (int i = 1; i <= n; i++) {
            spaces((n - i) * (w + 1) / 2);
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ + " ");
            }
            System.out.println();
        }
    }

    // 27. Right-angle triangle with numbers increasing by 1
    static void act27() {
        System.out.println("--- Activity 27: Right Triangle, Increasing Numbers ---");
        int n = readRows();
        int num = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ + " ");
            }
            System.out.println();
        }
    }

    // 28. Right-angle triangle, number repeated in a row
    static void act28() {
        System.out.println("--- Activity 28: Right Triangle, Repeated Numbers ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    // 29. Right-angle triangle 1 / 1 2 / 1 2 3 ...
    static void act29() {
        System.out.println("--- Activity 29: Right Triangle 1, 1 2, 1 2 3 ---");
        int n = readRows();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // 30. Diamond (n = rows in the top half including the widest row)
    static void act30() {
        System.out.println("--- Activity 30: Diamond ---");
        int n = readRange("Number of rows (half of the diamond): ", 1, 100);
        for (int i = 1; i <= n; i++) {
            oddStarRow(n, i);
        }
        for (int i = n - 1; i >= 1; i--) {
            oddStarRow(n, i);
        }
    }

    // 31. 1 / 1 2 1 / 1 2 3 2 1 ...
    static void act31() {
        System.out.println("--- Activity 31: Palindromic Number Pyramid ---");
        int n = readRows();
        int w = String.valueOf(n).length();
        for (int i = 1; i <= n; i++) {
            spaces((n - i) * (w + 1));
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}