package account;

public class savingsAccount extends Account{
	public savingsAccount(int accountNumber,double balance) {
		super(accountNumber,balance);
	}
	public void withdraw(double amount) {
		if(balance-amount>=500) {
			balance=balance-amount;
			System.out.println(amount+"Withdrawn From Saving");
		}
		else {
			System.out.println("Minimum Balance Required");
		}
	}
}
