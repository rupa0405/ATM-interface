package in;

import java.util.Scanner;

public class atm {
	    static double balance = 1000.0;
	    static String transactionHistory = "";

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        int option;

	        do {
	            System.out.println("\n--- ATM Menu ---");
	            System.out.println("1. Transaction History");
	            System.out.println("2. Withdraw");
	            System.out.println("3. Deposit");
	            System.out.println("4. Transfer");
	            System.out.println("5. Exit");
	            System.out.print("Choose an option: ");
	            option = sc.nextInt();

	            switch (option) {
	                case 1:
	                    System.out.println("--- Transaction History ---");
	                    System.out.println(transactionHistory.isEmpty() ? "No transactions yet." : transactionHistory);
	                    break;
	                case 2:
	                    System.out.print("Enter amount to withdraw: ");
	                    double withdraw = sc.nextDouble();
	                    if (withdraw <= balance) {
	                        balance -= withdraw;
	                        transactionHistory += "Withdrawn: ₹" + withdraw + "\n";
	                        System.out.println("Withdrawal successful.");
	                    } else {
	                        System.out.println("Insufficient balance.");
	                    }
	                    break;
	                case 3:
	                    System.out.print("Enter amount to deposit: ");
	                    double deposit = sc.nextDouble();
	                    balance += deposit;
	                    transactionHistory += "Deposited: ₹" + deposit + "\n";
	                    System.out.println("Deposit successful.");
	                    break;
	                case 4:
	                    System.out.print("Enter amount to transfer: ");
	                    double transfer = sc.nextDouble();
	                    if (transfer <= balance) {
	                        balance -= transfer;
	                        transactionHistory += "Transferred: ₹" + transfer + "\n";
	                        System.out.println("Transfer successful.");
	                    } else {
	                        System.out.println("Insufficient balance.");
	                    }
	                    break;
	                case 5:
	                    System.out.println("Exiting. Thank you for using the ATM.");
	                    break;
	                default:
	                    System.out.println("Invalid option. Try again.");
	            }

	            System.out.println("Current Balance: ₹" + balance);
	        } while (option != 5);

	        sc.close();
	    }
}
