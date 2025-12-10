package atm_Simulation;

public interface ATMInterface {
	void checkBalance();
    void deposit(double amount);
    void withdraw(double amount);
    void changePin(int oldPin, int newPin);
}
