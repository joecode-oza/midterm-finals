
package midterm_labact5;

import java.util.Scanner;

public class Midterm_LabAct5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the OOP Banking System");
        double openingBalance = readNonNegativeBalance(scanner);

        SavingsAccount savingsAccount = new SavingsAccount("SAV-1001", openingBalance);
        CheckingAccount checkingAccount = new CheckingAccount("CHK-2001", openingBalance);

        Account selectedAccount = savingsAccount;
        printAccountSummary(selectedAccount);

        boolean running = true;
        while (running) {
            showMenu();
            System.out.print("Choice: ");
            String rawChoice = scanner.nextLine().trim();

            int choice;
            try {
                choice = Integer.parseInt(rawChoice);
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Please enter a number from 1 to 5.");
                continue;
            }

            switch (choice) {
                case 1: {
                    double amount = readPositiveAmount(scanner, "Amount to withdraw: ");
                    if (amount > 0) {
                        selectedAccount.withdraw(amount);
                    }
                    break;
                }
                case 2: {
                    double amount = readPositiveAmount(scanner, "Amount to deposit: ");
                    if (amount > 0) {
                        selectedAccount.deposit(amount);
                    }
                    break;
                }
                case 3: {
                    printAccountSummary(selectedAccount);
                    break;
                }
                case 4: {
                    selectedAccount = (selectedAccount == savingsAccount) ? checkingAccount : savingsAccount;
                    printAccountSummary(selectedAccount);
                    break;
                }
                case 5: {
                    System.out.println("Thank you for using the system!");
                    running = false;
                    break;
                }
                default: {
                    System.out.println("Invalid choice. Please select an option from 1 to 5.");
                    break;
                }
            }
        }

        scanner.close();
    }

    static void showMenu() {
        System.out.println("1 Withdraw");
        System.out.println("2 Deposit");
        System.out.println("3 Show balance");
        System.out.println("4 Switch account");
        System.out.println("5 Exit");
    }

    static double readNonNegativeBalance(Scanner scanner) {
        while (true) {
            System.out.print("Opening balance: ");
            String input = scanner.nextLine().trim();
            try {
                double value = Double.parseDouble(input);
                if (Double.isNaN(value) || Double.isInfinite(value) || value < 0) {
                    System.out.println("Opening balance must be 0 or greater.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please enter a valid opening balance.");
            }
        }
    }

    static double readPositiveAmount(Scanner scanner, String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        try {
            double amount = Double.parseDouble(input);
            if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
                System.out.println("Transaction rejected: amount must be greater than 0.");
                return -1;
            }
            return amount;
        } catch (NumberFormatException e) {
            System.out.println("Transaction rejected: invalid numeric amount.");
            return -1;
        }
    }

    static void printAccountSummary(Account account) {
        System.out.printf("Current account: %s | Balance: $%.2f%n",
                account.getAccountType(), account.getBalance());
    }
}

abstract class Account {
    private final String accountNumber;
    private double balance;

    protected Account(String accountNumber, double openingBalance) {
        this.accountNumber = accountNumber;
        this.balance = Math.max(0.0, openingBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit rejected: amount must be positive.");
            return;
        }
        balance += amount;
        System.out.printf("New %s balance: $%.2f%n", getAccountType(), balance);
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal rejected: amount must be positive.");
            return;
        }
        double fee = calculateWithdrawalFee();
        double totalDeduction = amount + fee;
        if (balance < totalDeduction) {
            System.out.printf("Withdrawal rejected: insufficient funds (needed $%.2f including $%.2f fee, available $%.2f).%n",
                    totalDeduction, fee, balance);
            return;
        }
        balance -= totalDeduction;
        System.out.printf("Withdrawal fee: $%.2f | New %s balance: $%.2f%n",
                fee, getAccountType(), balance);
    }

    protected abstract double calculateWithdrawalFee();

    public abstract String getAccountType();
}

class SavingsAccount extends Account {

    public SavingsAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    protected double calculateWithdrawalFee() {
        return 0.0;
    }

    @Override
    public String getAccountType() {
        return "Savings";
    }
}

class CheckingAccount extends Account {
    private static final double WITHDRAWAL_FEE = 10.0;

    public CheckingAccount(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
    }

    @Override
    protected double calculateWithdrawalFee() {
        return WITHDRAWAL_FEE;
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }
}
