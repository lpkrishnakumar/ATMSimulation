import java.util.Scanner;
import java.util.ArrayList;

public class ATMSimulation {

    // Account Details
    static String accountHolder = "L.P.Krishna Kumar";
    static String cardNumber    = "1234 5678 9012 3456";
    static int pin              = 1234;
    static double balance       = 50000.00;
    static int attempts         = 0;
    static ArrayList<String> transactions = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║        Welcome to KK Bank        ║");
        System.out.println("║         ATM Simulation           ║");
        System.out.println("╚══════════════════════════════════╝");

        // Card Number
        System.out.print("\nEnter Card Number: ");
        String card = sc.nextLine();

        if(!card.equals(cardNumber)) {
            System.out.println("❌ Invalid Card Number!");
            System.out.println("Thank you. Goodbye!");
            return;
        }

        // PIN Verification
        boolean loggedIn = false;
        while(attempts < 3) {
            System.out.print("Enter PIN: ");
            int enteredPin = sc.nextInt();
            
            if(enteredPin == pin) {
                loggedIn = true;
                break;
            } else {
                attempts++;
                int remaining = 3 - attempts;
                if(remaining > 0) {
                    System.out.println("❌ Wrong PIN! " + 
                        remaining + " attempts left.");
                } else {
                    System.out.println("❌ Card Blocked!" +
                        " Too many wrong attempts!");
                }
            }
        }

        if(!loggedIn) {
            System.out.println("Thank you. Goodbye!");
            return;
        }

        System.out.println("\n✅ Login Successful!");
        System.out.println("Welcome, " + accountHolder + "!");

        // Main Menu
        int choice;
        do {
            System.out.println("\n================================");
            System.out.println("         ATM MAIN MENU          ");
            System.out.println("================================");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Change PIN");
            System.out.println("5. Mini Statement");
            System.out.println("6. Exit");
            System.out.println("================================");
            System.out.print("Enter choice (1-6): ");
            choice = sc.nextInt();

            switch(choice) {
                case 1: checkBalance(); break;
                case 2: depositMoney(sc); break;
                case 3: withdrawMoney(sc); break;
                case 4: changePin(sc); break;
                case 5: miniStatement(); break;
                case 6:
                    System.out.println("================================");
                    System.out.println("  Please collect your card.");
                    System.out.println("  Thank you for using KK Bank!");
                    System.out.println("================================");
                    break;
                default:
                    System.out.println("❌ Invalid choice!");
            }
        } while(choice != 6);

        sc.close();
    }

    // ==================
    // 1. Check Balance
    // ==================
    static void checkBalance() {
        System.out.println("\n--- Account Details ---");
        System.out.println("--------------------------------");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Card Number    : " + cardNumber);
        System.out.println("Available      ");
        System.out.println("Balance        : Rs." + 
            String.format("%.2f", balance));
        System.out.println("--------------------------------");
        transactions.add("Balance enquiry - Rs." + 
            String.format("%.2f", balance));
    }

    // ==================
    // 2. Deposit Money
    // ==================
    static void depositMoney(Scanner sc) {
        System.out.println("\n--- Deposit Money ---");
        System.out.print("Enter amount to deposit: Rs.");
        double amount = sc.nextDouble();

        if(amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        if(amount < 100) {
            System.out.println("❌ Minimum deposit is Rs.100!");
            return;
        }

        balance += amount;
        System.out.println("✅ Deposit Successful!");
        System.out.println("--------------------------------");
        System.out.println("Deposited : Rs." + 
            String.format("%.2f", amount));
        System.out.println("Balance   : Rs." + 
            String.format("%.2f", balance));
        System.out.println("--------------------------------");
        transactions.add("Deposited  Rs." + 
            String.format("%.2f", amount) + 
            " | Balance: Rs." + 
            String.format("%.2f", balance));
    }

    // ==================
    // 3. Withdraw Money
    // ==================
    static void withdrawMoney(Scanner sc) {
        System.out.println("\n--- Withdraw Money ---");
        System.out.println("Available Balance: Rs." + 
            String.format("%.2f", balance));
        System.out.print("Enter amount to withdraw: Rs.");
        double amount = sc.nextDouble();

        if(amount <= 0) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        if(amount < 500) {
            System.out.println("❌ Minimum withdrawal is Rs.500!");
            return;
        }

        if(amount > 10000) {
            System.out.println("❌ Maximum withdrawal is Rs.10,000!");
            return;
        }

        if(amount > balance) {
            System.out.println("❌ Insufficient balance!");
            System.out.println("Available: Rs." + 
                String.format("%.2f", balance));
            return;
        }

        if(balance - amount < 1000) {
            System.out.println("❌ Minimum balance Rs.1000 required!");
            return;
        }

        balance -= amount;
        System.out.println("✅ Withdrawal Successful!");
        System.out.println("--------------------------------");
        System.out.println("Withdrawn : Rs." + 
            String.format("%.2f", amount));
        System.out.println("Balance   : Rs." + 
            String.format("%.2f", balance));
        System.out.println("--------------------------------");
        System.out.println("Please collect your cash.");
        transactions.add("Withdrawn  Rs." + 
            String.format("%.2f", amount) + 
            " | Balance: Rs." + 
            String.format("%.2f", balance));
    }

    // ==================
    // 4. Change PIN
    // ==================
    static void changePin(Scanner sc) {
        System.out.println("\n--- Change PIN ---");
        System.out.print("Enter current PIN: ");
        int currentPin = sc.nextInt();

        if(currentPin != pin) {
            System.out.println("❌ Wrong PIN!");
            return;
        }

        System.out.print("Enter new PIN (4 digits): ");
        int newPin = sc.nextInt();

        if(String.valueOf(newPin).length() != 4) {
            System.out.println("❌ PIN must be 4 digits!");
            return;
        }

        System.out.print("Confirm new PIN: ");
        int confirmPin = sc.nextInt();

        if(newPin != confirmPin) {
            System.out.println("❌ PINs do not match!");
            return;
        }

        pin = newPin;
        System.out.println("✅ PIN changed successfully!");
        transactions.add("PIN changed successfully");
    }

    // ==================
    // 5. Mini Statement
    // ==================
    static void miniStatement() {
        System.out.println("\n--- Mini Statement ---");
        System.out.println("Account: " + accountHolder);
        System.out.println("--------------------------------");

        if(transactions.isEmpty()) {
            System.out.println("No transactions yet!");
            return;
        }

        int start = Math.max(0, transactions.size() - 5);
        System.out.println("Last " + 
            (transactions.size() - start) + 
            " transactions:");
        System.out.println();

        for(int i = start; i < transactions.size(); i++) {
            System.out.println((i+1) + ". " + 
                transactions.get(i));
        }
        System.out.println("--------------------------------");
        System.out.println("Current Balance: Rs." + 
            String.format("%.2f", balance));
    }
}