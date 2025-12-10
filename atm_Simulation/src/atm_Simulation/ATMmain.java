package atm_Simulation;

import java.util.Scanner;

public class ATMmain {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Account acc1 = new Account("1234567890", "Vijay Reddy", 1234, 10000.0);

        System.out.println("===== Welcome to ATM System =====");
        System.out.print("Enter your PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == acc1.getPin()) {
            ATMInterface atm = new ATMOperations(acc1);
            int choice;
            do {
                System.out.println("\n===== ATM MENU =====");
                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Change PIN");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.checkBalance();
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double deposit = sc.nextDouble();
                        atm.deposit(deposit);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double withdraw = sc.nextDouble();
                        atm.withdraw(withdraw);
                        break;
                    case 4:
                        System.out.print("Enter old PIN: ");
                        int oldPin = sc.nextInt();
                        if(oldPin==acc1.getPin())
                        {
                        System.out.print("Enter new PIN: ");
                        int newPin = sc.nextInt();
                        atm.changePin(oldPin, newPin);
                        }
                        else {
                        	System.out.println("Incorrect pin!");
                        }
                        break;
                    case 5:
                        System.out.println("Thank you for using the ATM!");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } while (choice != 5);
        } else {
            System.out.println("Invalid PIN! Access denied.");
        }

        sc.close();
	}

}
