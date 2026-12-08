package javapracticehub;
import java.util.HashMap;
import java.util.Scanner;

public class JavaPracticeHub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();
            System.out.print("Enter your choice (0 to exit): ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            System.out.println();
            switch (choice) {
                case 1 -> displayOddNumbers1To100();
                case 2 -> sumOfOddNumbers1To100();
                case 3 -> countOddNumbers1To100();
                case 4 -> sumOfFirstNNumbers(scanner);
                case 5 -> sumOfDigits(scanner);
                case 6 -> calculateElectricityBill(scanner);
                case 7 -> checkArmstrongNumber(scanner);
                case 8 -> armstrongNumbers1To1000();
                case 9 -> numberToWords(scanner);
                case 10 -> checkPalindromeNumber(scanner);
                case 11 -> palindromeNumbersUpToLimit(scanner);
                case 12 -> primeNumbers1To100();
                case 13 -> starTrianglePattern(scanner);
                case 14 -> alignedStarPyramidPattern(scanner);
                case 15 -> hourglassStarPattern(scanner);
                case 16 -> floydsTriangle(scanner);
                case 17 -> numberSequencePattern(scanner);
                case 18 -> palindromicNumberPyramid(scanner);
                case 19 -> sequentialNumberTriangle(scanner);
                case 20 -> increasingNumberTriangle(scanner);
                case 21 -> diamondNumberTriangle(scanner);
                case 22 -> mirroredNumberPyramid(scanner);
                case 23 -> invertedStarTriangle(scanner);
                case 24 -> splitStarRowPattern(scanner);
                case 25 -> starDiamondPattern(scanner);
                case 26 -> largestInArray();
                case 27 -> secondLargestInArray();
                case 28 -> largestAndSmallestInArray();
                case 29 -> largestAndSecondLargestAlt();
                case 30 -> indexOfLargestInArray();
                case 31 -> indexOfSmallestInArray();
                case 32 -> removeDuplicateFromSortedArray();
                case 33 -> oddAndEvenFromArray();
                case 34 -> addTwoMatrices();
                case 35 -> checkNullMatrix();
                case 36 -> checkDiagonalMatrix();
                case 37 -> linearSearch(scanner);
                case 38 -> binarySearch(scanner);
                case 39 -> calculateHcfAndLcm(scanner);
                case 40 -> volumeOfCube(scanner);
                case 41 -> reverseNumber(scanner);
                case 42 -> integerToRoman(scanner);
                case 43 -> countWordsInString(scanner);
                case 44 -> countDuplicateWords(scanner);
                case 45 -> removeDuplicateWords(scanner);
                case 46 -> wordFrequencyAndTotal(scanner);
                case 47 -> checkPalindromeString(scanner);
                case 48 -> removeVowels(scanner);
                case 49 -> capitalizeWords(scanner);
                case 50 -> splitCommaSeparated(scanner);
                case 51 -> asciiUppercaseLetters();
                case 52 -> replaceVowelsWithStar(scanner);
                case 53 -> characterPositionCount(scanner);
                case 54 -> reverseWordsInLine(scanner);
                case 55 -> reverseTextByWords(scanner);
                case 56 -> arrayMinMaxDifference(scanner);
                case 57 -> characterOccurrences(scanner);
                case 0 -> System.out.println("Exiting Java Practice Hub. Goodbye!");
                default -> System.out.println("Invalid option. Please choose between 0 and 57.");
            }
            System.out.println("\n----------------------------------------\n");
        } while (choice != 0);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== JAVA PRACTICE PROGRAMS MENU ===");
        System.out.println("1.  Display odd numbers (1-100)");
        System.out.println("2.  Sum of odd numbers (1-100)");
        System.out.println("3.  Total count of odd numbers (1-100)");
        System.out.println("4.  Sum of first N numbers");
        System.out.println("5.  Sum of digits of a number");
        System.out.println("6.  Calculate electricity bill");
        System.out.println("7.  Check if a number is Armstrong");
        System.out.println("8.  Armstrong numbers (1-1000)");
        System.out.println("9.  Number to words (Indian numbering units)");
        System.out.println("10. Check if a number is Palindrome");
        System.out.println("11. Palindrome numbers up to limit");
        System.out.println("12. Prime numbers (1-100) with sum & average");
        System.out.println("13. Star triangle pattern");
        System.out.println("14. Right-aligned star pyramid pattern");
        System.out.println("15. Hourglass/butterfly star pattern");
        System.out.println("16. Floyd's triangle");
        System.out.println("17. Number sequence pattern");
        System.out.println("18. Palindromic number pyramid");
        System.out.println("19. Sequential number triangle");
        System.out.println("20. Increasing row number triangle");
        System.out.println("21. Diamond number triangle");
        System.out.println("22. Mirrored number pyramid");
        System.out.println("23. Inverted star triangle");
        System.out.println("24. Split star row pattern");
        System.out.println("25. Star diamond pattern");
        System.out.println("26. Largest number in an array");
        System.out.println("27. Second largest number in an array");
        System.out.println("28. Largest and smallest number in an array");
        System.out.println("29. Largest and second largest (alt logic)");
        System.out.println("30. Index of largest number in an array");
        System.out.println("31. Index of smallest number in an array");
        System.out.println("32. Remove duplicate elements from sorted array");
        System.out.println("33. Print odd and even numbers from array");
        System.out.println("34. Add two 3x3 matrices");
        System.out.println("35. Check if matrix is a null matrix");
        System.out.println("36. Check if matrix is a diagonal matrix");
        System.out.println("37. Linear search");
        System.out.println("38. Binary search");
        System.out.println("39. Calculate HCF and LCM");
        System.out.println("40. Volume of a cube");
        System.out.println("41. Reverse a given number");
        System.out.println("42. Convert integer to Roman numerals");
        System.out.println("43. Count words in a string");
        System.out.println("44. Count duplicate words in a string");
        System.out.println("45. Remove duplicate words in a string");
        System.out.println("46. Count each word and total words");
        System.out.println("47. Check if string is a palindrome");
        System.out.println("48. Delete vowels in a string");
        System.out.println("49. Capitalize first letter of each word");
        System.out.println("50. Split a comma-separated string");
        System.out.println("51. ASCII values for A-Z");
        System.out.println("52. Replace vowels with '*'");
        System.out.println("53. Print character position count");
        System.out.println("54. Print reversed words in a line");
        System.out.println("55. Return string reversed by word");
        System.out.println("56. Difference of max and min in array");
        System.out.println("57. Count occurrences of each character");
    }

    // 1. Display odd numbers between 1 - 100
    private static void displayOddNumbers1To100() {
        System.out.println("The Odd Numbers are:");
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // 2. Sum of odd numbers between 1 - 100
    private static void sumOfOddNumbers1To100() {
        int sum = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                sum += i;
            }
        }
        System.out.println("The Sum Of 100 Odd Numbers are: " + sum);
    }

    // 3. Total number of odd numbers between 1 - 100
    private static void countOddNumbers1To100() {
        int count = 0;
        for (int i = 1; i <= 100; i++) {
            if (i % 2 != 0) {
                count++;
            }
        }
        System.out.println("The Count Of Odd Numbers are: " + count);
    }

    // 4. Find sum of first n numbers
    private static void sumOfFirstNNumbers(Scanner scanner) {
        System.out.print("Enter n (default 10): ");
        int n = scanner.nextInt();
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("The Sum Of " + n + " Numbers are: " + sum);
    }

    // 5. Find the sum of the digits of a number
    private static void sumOfDigits(Scanner scanner) {
        System.out.print("Enter a number (e.g., 251025): ");
        int num = scanner.nextInt();
        int temp = num;
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            sum += rem;
            num /= 10;
        }
        System.out.println("Sum of Digits of " + temp + " is " + sum);
    }

    // 6. Calculate electricity bill
    private static void calculateElectricityBill(Scanner scanner) {
        System.out.print("Enter units consumed (e.g., 123): ");
        int units = scanner.nextInt();
        int bill = 0;
        if (units > 100) {
            if (units >= 200) {
                if (units > 300) {
                    bill = units * 8;
                } else {
                    bill = units * 6;
                }
            } else {
                bill = units * 5;
            }
        }
        System.out.println("CHENNAI ELECTRICITY LTD, CHENNAI");
        System.out.println("Units Consumed : " + units);
        System.out.println("Total Bill: " + bill);
    }

    // 7. Find Armstrong number (sum of cubes of digits)
    private static void checkArmstrongNumber(Scanner scanner) {
        System.out.print("Enter a number (e.g., 153): ");
        int n = scanner.nextInt();
        int arg = n;
        int sum = 0;
        while (n > 0) {
            int r = n % 10;
            sum += (r * r * r);
            n /= 10;
        }
        if (arg == sum) {
            System.out.println("Given number is armstrong number: " + arg);
        } else {
            System.out.println("Given number is not armstrong number: " + arg);
        }
    }

    // 8. Armstrong numbers between 1 to 1000
    private static void armstrongNumbers1To1000() {
        int limit = 1000;
        System.out.print("Armstrong numbers from 1 to " + limit + ": ");
        for (int i = 1; i <= limit; i++) {
            int num = i;
            int sum = 0;
            while (num > 0) {
                int rem = num % 10;
                sum += (rem * rem * rem);
                num /= 10;
            }
            if (sum == i) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // 9. Print given number in words
    private static void numberToWords(Scanner scanner) {
        System.out.print("Enter a number greater than 0 (e.g., 28): ");
        int n = scanner.nextInt();
        if (n <= 0) {
            System.out.println("Enter numbers greater than 0");
            return;
        }
        System.out.print(n + " -> ");
        printWordPart(n / 1000000000, " Hundred");
        printWordPart((n / 10000000) % 100, " crore");
        printWordPart((n / 100000) % 100, " lakh");
        printWordPart((n / 1000) % 100, " thousand");
        printWordPart((n / 100) % 10, " hundred");
        printWordPart(n % 100, "");
        System.out.println();
    }

    private static void printWordPart(int n, String suffix) {
        String[] one = {
            "", " One", " Two", " Three", " Four", " Five", " Six", " Seven", " Eight", " Nine",
            " Ten", " Eleven", " Twelve", " Thirteen", " Fourteen", " Fifteen", " Sixteen",
            " Seventeen", " Eighteen", " Nineteen"
        };
        String[] ten = {
            "", "", " Twenty", " Thirty", " Forty", " Fifty", " Sixty", " Seventy", " Eighty", " Ninety"
        };
        if (n > 19) {
            System.out.print(ten[n / 10] + one[n % 10]);
        } else {
            System.out.print(one[n]);
        }
        if (n > 0) {
            System.out.print(suffix);
        }
    }

    // 10. Check if given number is Palindrome
    private static void checkPalindromeNumber(Scanner scanner) {
        System.out.print("Enter a number (e.g., 121): ");
        int n = scanner.nextInt();
        int pal = n;
        int rev = 0;
        while (n > 0) {
            int r = n % 10;
            rev = rev * 10 + r;
            n /= 10;
        }
        if (rev == pal) {
            System.out.println("The given no is palindrome " + rev);
        } else {
            System.out.println("The given no is not palindrome " + rev);
        }
    }

    // 11. Print palindrome numbers up to limit
    private static void palindromeNumbersUpToLimit(Scanner scanner) {
        System.out.print("Enter upper limit (e.g., 50): ");
        int limit = scanner.nextInt();
        System.out.print("Palindrome numbers from 1 to " + limit + ": ");
        for (int i = 1; i <= limit; i++) {
            int n = i;
            int rev = 0;
            while (n > 0) {
                int b = n % 10;
                rev = rev * 10 + b;
                n /= 10;
            }
            if (rev == i) {
                System.out.print(i + " ");
            }
        }
        System.out.println();
    }

    // 12. Prime numbers from 1 to 100 and find sum and average
    private static void primeNumbers1To100() {
        int sum = 0;
        int primeCount = 0;
        System.out.println("Prime numbers from 1 to 100 are :");
        for (int i = 1; i <= 100; i++) {
            int counter = 0;
            for (int num = i; num >= 1; num--) {
                if (i % num == 0) {
                    counter++;
                }
            }
            if (counter == 2) {
                System.out.print(i + " ");
                sum += i;
                primeCount++;
            }
        }
        double avg = primeCount > 0 ? (double) sum / primeCount : 0.0;
        System.out.println("\nSum of primes: " + sum);
        System.out.printf("Average of primes: %.2f%n", avg);
    }

    // 13. Star triangle pattern
    private static void starTrianglePattern(Scanner scanner) {
        System.out.print("Enter number of rows (e.g., 4): ");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 14. Right-aligned star pyramid pattern
    private static void alignedStarPyramidPattern(Scanner scanner) {
        System.out.print("Enter number of rows (e.g., 5): ");
        int rows = scanner.nextInt();
        int k = rows * 2 - 2;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < k; j++) {
                System.out.print(" ");
            }
            k -= 2;
            for (int j = 0; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    // 15. Hourglass/butterfly star pattern
    private static void hourglassStarPattern(Scanner scanner) {
        System.out.print("Enter n value (e.g., 4): ");
        int n = scanner.nextInt();
        int p = n;
        int q = n;

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int k = p * 2; k < n * 2 - 1; k++) {
                System.out.print(" ");
            }
            for (int l = i; l != 0; l--) {
                if (l == n) {
                    continue;
                }
                System.out.print("*");
            }
            p--;
            System.out.println();
        }

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int k = q * 2 - 2; k > 1; k--) {
                System.out.print(" ");
            }
            for (int m = i; m != 0; m--) {
                if (m == n) {
                    continue;
                }
                System.out.print("*");
            }
            System.out.println();
            q--;
        }
    }

    // 16. Print Floyd's triangle
    private static void floydsTriangle(Scanner scanner) {
        System.out.print("Enter the number of rows: ");
        int rows = scanner.nextInt();
        System.out.println("Floyd's Triangle Generated:");
        int count = 1;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(count + " ");
                count++;
            }
            System.out.println();
        }
    }

    // 17. Print numbers in sequence way
    private static void numberSequencePattern(Scanner scanner) {
        System.out.print("Enter number of rows (e.g., 8): ");
        int n = scanner.nextInt();
        int a = 3;
        int b = 4;
        for (int i = 1; i <= n; i++) {
            int c = a + b;
            System.out.println(a + " " + b + " " + c);
            a = c;
            b = b + 1;
        }
    }

    // 18. Palindromic number pyramid (1, 121, 12321...)
    private static void palindromicNumberPyramid(Scanner scanner) {
        System.out.print("Enter N value (e.g., 5): ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // 19. Sequential number triangle up to 5 rows
    private static void sequentialNumberTriangle(Scanner scanner) {
        System.out.print("Enter number of rows (default 5): ");
        int rows = scanner.nextInt();
        int num = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }
    }

    // 20. Increasing number triangle (1 / 1 2 / 1 2 3...)
    private static void increasingNumberTriangle(Scanner scanner) {
        System.out.print("Enter the Row value n: ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" " + j);
            }
            System.out.println();
        }
    }

    // 21. Diamond number triangle
    private static void diamondNumberTriangle(Scanner scanner) {
        System.out.print("Enter n value (e.g., 5): ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" " + j);
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(" " + j);
            }
            System.out.println();
        }
    }

    // 22. Mirrored number pyramid (e.g., 212, 32123...)
    private static void mirroredNumberPyramid(Scanner scanner) {
        System.out.print("Enter n value (e.g., 5): ");
        int n = scanner.nextInt();
        int a = n;
        for (int i = 1; i <= n; i++) {
            for (int j = a; j > 1; j--) {
                System.out.print(" ");
            }
            for (int k = i; k != 0; k--) {
                System.out.print(k);
            }
            a--;
            for (int l = 2; l <= i; l++) {
                System.out.print(l);
            }
            System.out.println();
        }
    }

    // 23. Inverted star triangle
    private static void invertedStarTriangle(Scanner scanner) {
        System.out.print("How many rows you want? ");
        int t = scanner.nextInt();
        for (int j = 0; j < t; j++) {
            for (int i = t - 1; i >= j; i--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 24. Split star row pattern
    private static void splitStarRowPattern(Scanner scanner) {
        System.out.print("Enter number of rows (default 3): ");
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = (n - i); j >= 2; j--) {
                System.out.print(" ");
            }
            for (int k = i; k >= 0; k--) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 25. Star diamond pattern
    private static void starDiamondPattern(Scanner scanner) {
        System.out.print("Enter half-diamond height (default 5): ");
        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k < (i * 2); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }
            for (int k = 1; k < (i * 2); k++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // 26. Largest number in an array
    private static void largestInArray() {
        int[] a = {20, 30, 50, 4, 71, 100};
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
        }
        System.out.println("The Given Array Element is:");
        for (int value : a) {
            System.out.println(value);
        }
        System.out.println("From The Array Element Largest Number is: " + max);
    }

    // 27. Second largest number in an array
    private static void secondLargestInArray() {
        int[] arr = {14, 46, 47, 86, 92, 52, 48, 36, 66, 85};
        int largest = arr[0];
        int secondLargest = arr[0];
        System.out.println("The given array is:");
        for (int value : arr) {
            System.out.print(value + "\t");
        }
        for (int value : arr) {
            if (value > largest) {
                secondLargest = largest;
                largest = value;
            } else if (value > secondLargest && value != largest) {
                secondLargest = value;
            }
        }
        System.out.println("\nSecond largest number is: " + secondLargest);
    }

    // 28. Largest and smallest number in an array
    private static void largestAndSmallestInArray() {
        int[] a = {23, 34, 13, 64, 72, 90, 10, 15, 9, 27};
        int min = a[0];
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max) {
                max = a[i];
            }
            if (a[i] < min) {
                min = a[i];
            }
        }
        System.out.println("Largest Number in a given array is: " + max);
        System.out.println("Smallest Number in a given array is: " + min);
    }

    // 29. Largest and second largest in an array
    private static void largestAndSecondLargestAlt() {
        int[] nums = {5, 34, 78, 2, 45, 1, 99, 23};
        int maxOne = 0;
        int maxTwo = 0;
        for (int num : nums) {
            if (maxOne < num) {
                maxTwo = maxOne;
                maxOne = num;
            } else if (maxTwo < num) {
                maxTwo = num;
            }
        }
        System.out.println("Largest Number: " + maxOne);
        System.out.println("Second Largest Number: " + maxTwo);
    }

    // 30. Index of the largest number in an array
    private static void indexOfLargestInArray() {
        int[] a = {12, 44, 23, 56, 23, 78, 13};
        int max = a[0];
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (max < a[i]) {
                max = a[i];
                index = i;
            }
        }
        System.out.println("Index position of Maximum value in an array is: " + index);
    }

    // 31. Index of the smallest number in an array
    private static void indexOfSmallestInArray() {
        int[] a = {12, 44, 23, 56, 9, 23, 78, 13};
        int min = a[0];
        int index = 0;
        for (int i = 0; i < a.length; i++) {
            if (min > a[i]) {
                min = a[i];
                index = i;
            }
        }
        System.out.println("Index position of Smallest value in a given array is : " + index);
    }

    // 32. Remove duplicate elements in a sorted array
    private static void removeDuplicateFromSortedArray() {
        int[] input1 = {2, 3, 6, 6, 8, 9, 10, 10, 10, 12, 12};
        int[] output = removeDuplicates(input1);
        System.out.println("Input Elements:");
        for (int i : input1) {
            System.out.print(i + " ");
        }
        System.out.println("\nOutput Elements:");
        for (int i : output) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    private static int[] removeDuplicates(int[] input) {
        if (input.length < 2) {
            return input;
        }
        int[] temp = input.clone();
        int j = 0;
        int i = 1;
        while (i < temp.length) {
            if (temp[i] == temp[j]) {
                i++;
            } else {
                temp[++j] = temp[i++];
            }
        }
        int[] output = new int[j + 1];
        for (int k = 0; k < output.length; k++) {
            output[k] = temp[k];
        }
        return output;
    }

    // 33. Print odd and even numbers from an array
    private static void oddAndEvenFromArray() {
        int[] a = {33, 2, 4, 71, 88, 92, 9, 1};
        for (int i = 0; i < a.length; i++) {
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] > a[j]) {
                    int temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                }
            }
        }
        System.out.print("Input numbers :");
        for (int num : a) {
            System.out.print(" " + num);
        }
        System.out.print("\nOdd numbers :");
        for (int num : a) {
            if (num % 2 != 0) {
                System.out.print(" " + num);
            }
        }
        System.out.print("\nEven numbers :");
        for (int num : a) {
            if (num % 2 == 0) {
                System.out.print(" " + num);
            }
        }
        System.out.println();
    }

    // 34. Add two matrices
    private static void addTwoMatrices() {
        int[][] a = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        int[][] b = {{10, 11, 12}, {13, 14, 15}, {16, 17, 18}};
        int[][] c = new int[3][3];

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                c[i][j] = a[i][j] + b[i][j];
            }
        }
        System.out.println("The Addition Matrix of 'A' and 'B' Value:");
        for (int[] row : c) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    // 35. Check if given matrix is null matrix
    private static void checkNullMatrix() {
        int[][] a = {{0, 0, 0}, {0, 0, 1}, {0, 0, 0}};
        boolean isNull = true;
        for (int[] row : a) {
            for (int val : row) {
                if (val != 0) {
                    isNull = false;
                    break;
                }
            }
            if (!isNull) {
                break;
            }
        }
        System.out.println("The Given Matrix Value:");
        for (int[] row : a) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println(isNull ? "The Given Matrix is a Null Matrix" : "The Given Matrix is not a Null Matrix");
    }

    // 36. Check if given matrix is diagonal matrix
    private static void checkDiagonalMatrix() {
        int[][] a = {{1, 0, 1}, {0, 3, 0}, {0, 0, 3}};
        boolean isDiagonal = true;
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (i == j) {
                    if (a[i][j] == 0) {
                        isDiagonal = false;
                        break;
                    }
                } else if (a[i][j] != 0) {
                    isDiagonal = false;
                    break;
                }
            }
            if (!isDiagonal) {
                break;
            }
        }
        System.out.println("The Given Matrix Value:");
        for (int[] row : a) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println(isDiagonal ? "The Given Matrix is a Diagonal Matrix" : "The Given Matrix is not a Diagonal Matrix");
    }

    // 37. Linear search
    private static void linearSearch(Scanner scanner) {
        System.out.print("Enter number of elements: ");
        int num = scanner.nextInt();
        int[] array = new int[num];
        System.out.println("Enter " + num + " integers:");
        for (int i = 0; i < num; i++) {
            array[i] = scanner.nextInt();
        }
        System.out.print("Enter the search value: ");
        int searchVal = scanner.nextInt();

        int i;
        for (i = 0; i < num; i++) {
            if (array[i] == searchVal) {
                System.out.println(searchVal + " is present at location " + (i + 1));
                break;
            }
        }
        if (i == num) {
            System.out.println(searchVal + " is not exist in array.");
        }
    }

    // 38. Binary search
    private static void binarySearch(Scanner scanner) {
        System.out.print("Enter number of elements: ");
        int num = scanner.nextInt();
        int[] array = new int[num];
        System.out.println("Enter " + num + " sorted integers:");
        for (int counter = 0; counter < num; counter++) {
            array[counter] = scanner.nextInt();
        }
        System.out.print("Enter the search value: ");
        int item = scanner.nextInt();

        int first = 0;
        int last = num - 1;
        int middle = (first + last) / 2;

        while (first <= last) {
            if (array[middle] < item) {
                first = middle + 1;
            } else if (array[middle] == item) {
                System.out.println(item + " found at location " + (middle + 1) + ".");
                break;
            } else {
                last = middle - 1;
            }
            middle = (first + last) / 2;
        }
        if (first > last) {
            System.out.println(item + " is not found.");
        }
    }

    // 39. Calculate HCF and LCM
    private static void calculateHcfAndLcm(Scanner scanner) {
        System.out.print("Enter first number (e.g., 6): ");
        int x = scanner.nextInt();
        System.out.print("Enter second number (e.g., 10): ");
        int y = scanner.nextInt();

        int a = x;
        int b = y;
        while (b != 0) {
            int t = b;
            b = a % b;
            a = t;
        }
        int hcf = a;
        int lcm = (x * y) / hcf;
        System.out.println("HCF and LCM of: " + x + " and " + y + " is :");
        System.out.println("HCF = " + hcf);
        System.out.println("LCM = " + lcm);
    }

    // 40. Find volume of cube
    private static void volumeOfCube(Scanner scanner) {
        System.out.print("Enter side length (e.g., 5): ");
        int side = scanner.nextInt();
        float volume = side * side * side;
        System.out.println("Volume of Cube: " + volume);
    }

    // 41. Print reverse of a given number
    private static void reverseNumber(Scanner scanner) {
        System.out.print("Enter a number (e.g., 1234): ");
        int num = scanner.nextInt();
        int no = num;
        int rev = 0;
        while (num > 0) {
            int rem = num % 10;
            rev = rem + (rev * 10);
            num /= 10;
        }
        System.out.println("Number = " + no);
        System.out.println("Reverse = " + rev);
    }

    // 42. Convert integer to Roman letters
    private static void integerToRoman(Scanner scanner) {
        int[] bases = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "I");
        map.put(4, "IV");
        map.put(5, "V");
        map.put(9, "IX");
        map.put(10, "X");
        map.put(40, "XL");
        map.put(50, "L");
        map.put(90, "XC");
        map.put(100, "C");
        map.put(400, "CD");
        map.put(500, "D");
        map.put(900, "CM");
        map.put(1000, "M");

        System.out.print("Enter the number: ");
        int no = scanner.nextInt();
        int temp = no;
        StringBuilder result = new StringBuilder();
        for (int base : bases) {
            while (temp >= base) {
                result.append(map.get(base));
                temp -= base;
            }
        }
        System.out.println(no + " ---> " + result);
    }

    // 43. Count number of words in given string
    private static void countWordsInString(Scanner scanner) {
        System.out.print("Enter a string: ");
        String s = scanner.nextLine();
        if (s.trim().isEmpty()) {
            System.out.println("Number of words in a string 0");
            return;
        }
        int count = 1;
        for (int i = 0; i < s.length() - 1; i++) {
            if ((s.charAt(i) == ' ') && (s.charAt(i + 1) != ' ')) {
                count++;
            }
        }
        System.out.println("Number of words in a string " + count);
    }

    // 44. Count number of duplicate words in given string
    private static void countDuplicateWords(Scanner scanner) {
        System.out.print("Enter a string (default: Welcome to Java Session Session Session): ");
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            input = "Welcome to Java Session Session Session";
        }
        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            int wrc = 1;
            for (int j = i + 1; j < words.length; j++) {
                if (words[i].equals(words[j])) {
                    wrc++;
                    words[j] = "0";
                }
            }
            if (!words[i].equals("0")) {
                System.out.println(words[i] + "--" + wrc);
            }
        }
    }

    // 45. Remove duplicate words in given string
    private static void removeDuplicateWords(Scanner scanner) {
        System.out.print("Enter a string (default: Welcome to Java Session Java Session Session Java): ");
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            input = "Welcome to Java Session Java Session Session Java";
        }
        String[] words = input.split(" ");
        for (int i = 0; i < words.length; i++) {
            if (words[i] != null) {
                for (int j = i + 1; j < words.length; j++) {
                    if (words[i].equals(words[j])) {
                        words[j] = null;
                    }
                }
            }
        }
        for (String word : words) {
            if (word != null) {
                System.out.println(word);
            }
        }
    }

    // 46. Count each word and total number of words in given string
    private static void wordFrequencyAndTotal(Scanner scanner) {
        System.out.print("Enter a string (default: apple banna apple fruit fruit apple hello hi hi hello hi): ");
        String st = scanner.nextLine();
        if (st.isEmpty()) {
            st = "apple banna apple fruit fruit apple hello hi hi hello hi";
        }
        String[] words = st.split("\\s+");
        int[] fr = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            fr[i] = 0;
            for (String word : words) {
                if (words[i].equals(word)) {
                    fr[i]++;
                }
            }
        }
        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words.length; j++) {
                if (words[i].equals(words[j]) && i != j) {
                    words[i] = "";
                }
            }
        }
        int total = 0;
        System.out.println("Words and words count:");
        for (int i = 0; i < words.length; i++) {
            if (!words[i].isEmpty()) {
                System.out.println(words[i] + "=" + fr[i]);
                total += fr[i];
            }
        }
        System.out.println("Total words counted: " + total);
    }

    // 47. Reverse string and check whether it is palindrome or not
    private static void checkPalindromeString(Scanner scanner) {
        System.out.print("Enter a string (default: AMMA): ");
        String inpstr = scanner.nextLine();
        if (inpstr.isEmpty()) {
            inpstr = "AMMA";
        }
        char[] inpArray = inpstr.toCharArray();
        char[] revArray = new char[inpArray.length];
        int j = 0;
        for (int i = inpArray.length - 1; i >= 0; i--) {
            revArray[j++] = inpArray[i];
        }
        String revstr = String.valueOf(revArray);
        if (inpstr.equals(revstr)) {
            System.out.println("The given string is a Palindrome");
        } else {
            System.out.println("The given string is not a Palindrome");
        }
    }

    // 48. Delete vowels in a given string
    private static void removeVowels(Scanner scanner) {
        System.out.print("Enter a string (default: Welcome to Candid Java Programming): ");
        String str = scanner.nextLine();
        if (str.isEmpty()) {
            str = "Welcome to Candid Java Programming";
        }
        System.out.println("Input String : " + str);
        System.out.println(str.replaceAll("[AaEeIiOoUu]", ""));
    }

    // 49. Capitalize first letter of each word in string
    private static void capitalizeWords(Scanner scanner) {
        System.out.print("Enter a string (default: welcome to candid java program): ");
        String str = scanner.nextLine();
        if (str.isEmpty()) {
            str = "welcome to candid java program";
        }
        StringBuilder result = new StringBuilder(str.length());
        String[] words = str.split("\\s+");
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
            }
        }
        System.out.println(result.toString().trim());
    }

    // 50. Split a comma-separated string
    private static void splitCommaSeparated(Scanner scanner) {
        System.out.print("Enter comma-separated text (default: Welcome, to, Java Session Session Session): ");
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            input = "Welcome, to, Java Session Session Session";
        }
        String[] words = input.split(",");
        for (String word : words) {
            System.out.println(word.trim());
        }
    }

    // 51. Convert ASCII value (65-90) to character
    private static void asciiUppercaseLetters() {
        for (int i = 65; i <= 90; i++) {
            char c = (char) i;
            System.out.println(i + " = " + c);
        }
    }

    // 52. Replace vowels with '*'
    private static void replaceVowelsWithStar(Scanner scanner) {
        System.out.print("Enter a string (default: Welcome to Candid Java Programming): ");
        String str = scanner.nextLine();
        if (str.isEmpty()) {
            str = "Welcome to Candid Java Programming";
        }
        System.out.println("Input String: " + str);
        System.out.println(str.replaceAll("[AaEeIiOoUu]", "*"));
    }

    // 53. Print character position count in a given string
    private static void characterPositionCount(Scanner scanner) {
        System.out.print("Enter a string (default: CANDIDJAVA): ");
        String s = scanner.nextLine();
        if (s.isEmpty()) {
            s = "CANDIDJAVA";
        }
        char[] chars = s.toCharArray();
        int pos = 1;
        for (char output : chars) {
            System.out.print(output + " " + pos + " ");
            pos++;
        }
        System.out.println();
    }

    // 54. Print reversed string by word in given line
    private static void reverseWordsInLine(Scanner scanner) {
        System.out.print("Enter a line (default: Welcome to Java Session): ");
        String input = scanner.nextLine();
        if (input.isEmpty()) {
            input = "Welcome to Java Session";
        }
        String[] words = input.split(" ");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        System.out.println();
    }

    // 55. Return string as reverse text by word
    private static void reverseTextByWords(Scanner scanner) {
        System.out.print("Enter a string (default: Welcome to Java Programming and Dotnet Programming): ");
        String str = scanner.nextLine();
        if (str.isEmpty()) {
            str = "Welcome to Java Programming and Dotnet Programming";
        }
        String[] wordsCount = str.split(" ");
        System.out.println("The Given String is:\n" + str + "\n");
        System.out.println("After Reverse String is:");
        for (int i = wordsCount.length; i > 0; i--) {
            System.out.print(wordsCount[i - 1] + " ");
        }
        System.out.println();
    }

    // 56. Difference of minimum and maximum numbers in array
    private static void arrayMinMaxDifference(Scanner scanner) {
        System.out.print("Enter number of elements you want to enter: ");
        int n = scanner.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter [" + (i + 1) + "] element: ");
            arr[i] = scanner.nextInt();
        }
        int maxVal = arr[0];
        int minVal = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
            if (arr[i] < minVal) {
                minVal = arr[i];
            }
        }
        System.out.println("Maximum value is :" + maxVal);
        System.out.println("Minimum value is :" + minVal);
        System.out.println("Difference between Minimum and Maximum in array is: " + (maxVal - minVal));
    }

    // 57. Count occurrences of each character
    private static void characterOccurrences(Scanner scanner) {
        final int MAX_CHAR = 256;
        System.out.print("Enter a string (default: geeksforgeeks): ");
        String str = scanner.nextLine();
        if (str.isEmpty()) {
            str = "geeksforgeeks";
        }
        int[] count = new int[MAX_CHAR];
        int len = str.length();
        for (int i = 0; i < len; i++) {
            count[str.charAt(i)]++;
        }
        char[] ch = new char[len];
        for (int i = 0; i < len; i++) {
            ch[i] = str.charAt(i);
            int find = 0;
            for (int j = 0; j <= i; j++) {
                if (str.charAt(i) == ch[j]) {
                    find++;
                }
            }
            if (find == 1) {
                System.out.println("Number of Occurrence of " + str.charAt(i) + " is: " + count[str.charAt(i)]);
            }
        }
    }
}
