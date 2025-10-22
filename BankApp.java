import java.util.*;

class BankAccount {
    private String accountNumber;
    private String accountHolder;
    private double balance;

    public BankAccount(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited: ₹" + amount);
        } else {
            System.out.println("⚠️ Deposit amount must be positive.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("⚠️ Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("⚠️ Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("✅ Withdrawn: ₹" + amount);
        }
    }

    public void displayDetails() {
        System.out.println("\n📄 Account Details:");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Current Balance: ₹" + balance);
    }
}

public class BankApp {
    private static Map<String, BankAccount> accounts = new HashMap<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n🏦===== BANK ACCOUNT MANAGEMENT =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. View All Accounts");
            System.out.println("6. Exit");
            System.out.print("👉 Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewAllAccounts();
                    break;
                case 6:
                    System.out.println("👋 Thank you for using our bank system!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("⚠️ Invalid choice. Try again.");
            }
        }
    }

    private static void createAccount() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        if (accounts.containsKey(accNum)) {
            System.out.println("⚠️ Account already exists!");
            return;
        }

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Initial Deposit: ₹");
        double deposit = sc.nextDouble();

        BankAccount account = new BankAccount(accNum, name, deposit);
        accounts.put(accNum, account);

        System.out.println("✅ Account Created Successfully!");
    }

    private static void depositMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        BankAccount acc = accounts.get(accNum);
        if (acc == null) {
            System.out.println("⚠️ Account not found!");
            return;
        }

        System.out.print("Enter Deposit Amount: ₹");
        double amount = sc.nextDouble();

        acc.deposit(amount);
    }

    private static void withdrawMoney() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        BankAccount acc = accounts.get(accNum);
        if (acc == null) {
            System.out.println("⚠️ Account not found!");
            return;
        }

        System.out.print("Enter Withdrawal Amount: ₹");
        double amount = sc.nextDouble();

        acc.withdraw(amount);
    }

    private static void checkBalance() {
        System.out.print("Enter Account Number: ");
        String accNum = sc.nextLine();

        BankAccount acc = accounts.get(accNum);
        if (acc == null) {
            System.out.println("⚠️ Account not found!");
        } else {
            acc.displayDetails();
        }
    }

    private static void viewAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("⚠️ No accounts registered yet.");
            return;
        }

        System.out.println("\n📋 List of Registered Accounts:");
        for (BankAccount acc : accounts.values()) {
            System.out.println("• " + acc.getAccountNumber() + " - " + acc.getAccountHolder() + " (₹" + acc.getBalance() + ")");
        }
    }
}
