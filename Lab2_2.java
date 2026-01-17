package pac2;

class Account{
	protected double balance;
	Account(double balance){
		this.balance=balance;
	}
	
	public boolean withdraw(double amount) {
		if(amount<=balance) {
			balance-=amount;
			return true;
		}
		return false;
	}
}

class SavingAccount extends Account{
	private final double minimumBalance=1000;
	SavingAccount(double balance){
		super(balance);
	}
	
	public boolean withdraw(double amount) {
		return (balance-amount>=minimumBalance)&& super.withdraw(amount);
	}
}


class CurrentAccount extends Account{
	private double overdraftLimit;
	CurrentAccount(double balance,double overdraftLimit){
		super(balance);
		this.overdraftLimit=overdraftLimit;
	}
	public boolean withdraw(double amount) {
		if(balance+ overdraftLimit>=amount) {
			balance-=amount;
			return true;
		}
		return false;
	}
}

public class Lab2_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account a1=new SavingAccount(5000);
		Account a2=new CurrentAccount(2000,3000);
		a1.withdraw(3500);
		a2.withdraw(4500);
		
		System.out.println("Saving Account:"+ a1.balance);
		System.out.println("Current Account:"+ a2.balance);
		
	}

}
