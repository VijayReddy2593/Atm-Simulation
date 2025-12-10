package atm_Simulation;

public class ATMOperations implements ATMInterface {
	private Account account;

	public ATMOperations(Account account) {
		this.account = account;
	}

	@Override
	public void checkBalance() {
		System.out.println("Current Balance: ₹" + account.getBalance());
	}

	@Override
	public void deposit(double amount) {
		if (amount > 0) {
			double newBalance = account.getBalance() + amount;
			account.setBalance(newBalance);
			System.out.println("₹" + amount + " deposited successfully!");
		} else {
			System.out.println("Invalid amount!");
		}
	}

	@Override
	public void withdraw(double amount) {
		if (amount > 0 && amount <= account.getBalance()) {
			double newBalance = account.getBalance() - amount;
			account.setBalance(newBalance);
			System.out.println("₹" + amount + " withdrawn successfully!");
		} else {
			System.out.println("Insufficient balance or invalid amount!");
		}
	}

	@Override
	public void changePin(int oldPin, int newPin) {
		if (oldPin == account.getPin()) {
            account.setPin(newPin);
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("Incorrect old PIN!");
        }

	}
}
