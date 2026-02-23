import java.util.Scanner;
class BankAccount {
	private String accountNumber;
	private String accountHolder;
	private double balance;
	
	public BankAccount() {
        accountNumber = "N/A";
        accountHolder = "N/A";
        balance = 0.0;
    }
	
	public BankAccount(String accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
    }
	
	public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Updated Balance: " + balance);
        }
    }
	
	public void withdraw(double amount) {
		if (amount > balance) {
            System.out.println("Insufficient balance!");
            System.out.println("Balance remains: " + balance);
        } else {
            balance -= amount;
            System.out.println("Updated Balance: " + balance);
        }
	}
	
	public void displayAccountDetails() {
		System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Balance: " + balance);
        System.out.println();
	}

}

public class BankSystem {
	 public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
 
 BankAccount defaultAccount = new BankAccount();
 System.out.println("Default Account Details:");
 defaultAccount.displayAccountDetails();
 
 System.out.print("Enter account number: ");
 String accNo = sc.nextLine();

 System.out.print("Enter account holder name: ");
 String holderName = sc.nextLine();

 System.out.print("Enter initial balance: ");
 double initialBalance = sc.nextDouble();

 BankAccount userAccount = new BankAccount(accNo, holderName, initialBalance);
 System.out.println("\nPerforming transactions...");

 System.out.print("Deposit amount: ");
 double depositAmount = sc.nextDouble();
 userAccount.deposit(depositAmount);
 
 System.out.print("\nWithdraw amount: ");
 double withdrawAmount = sc.nextDouble();
 userAccount.withdraw(withdrawAmount);
 
 System.out.println("\nFinal Account Details:");
 userAccount.displayAccountDetails();
}
}