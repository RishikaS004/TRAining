package pac2;
import java.util.*;

public class person{
	private String name;
	private float age;
	
	public person(String name,float age) {
		this.name=name;
		this.age=age;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public float getAge() {
		return age;
	}

	public void setAge(float age) {
		this.age = age;
	}
	
	public String toString() {
		return "Person{name='"+name+"', age="+age+"}";
	}
}

public class Acc{
	private static long accC=1001;
	private long accNum;
	protected double balance;
	private person accH;
	
	public Acc(person accH,double balance) {
		if(balance<500) {
			throw new IllegalArgumentException("Minimum Balance");
		}
		this.accNum=accC++;
		this.accH=accH;
		this.balance=balance;
	}
	
	public void deposit(double amount) {
		if(amount<=0) {
			System.out.println("Invalid");
		}
		return;
	}
	
	balance+=amount;
	public static long getAccC() {
			return accC;
	}

	public long getAccNum() {
			return accNum;
	}

	public double getBalance() {
		return balance;
	}

	public person getAccH() {
		return accH;
	}
	
	public String toString() {
		return "Account{accNum="+accN+",balance="+balance+", account holder="+accH"}";
	} 
}

public void withdraw(double amount) {
	if(balance-amount<500) {
		System.out.println("Withdraw denied");
	}
	balance-=amount;
}

public class SavingsAccount extends Acc{
    private final double minimumBalance = 500;
 
    public SavingsAccount(person accH, double balance) {
        super(accH, balance);
    }
 
    public void withdraw(double amount) {
        if (balance - amount < minimumBalance) {
            System.out.println("SavingsAccount: Minimum balance violation");
            return;
        }
        balance -= amount;
    }
}

public class CurrentAccount extends Acc{
    private double overdraftLimit;
 
    public CurrentAccount(person accH, double balance, double overdraftLimit) {
        super(accH, balance);
        this.overdraftLimit = overdraftLimit;
    }
 
    @Override
    public void withdraw(double amount) {
        if (balance + overdraftLimit < amount) {
            System.out.println("CurrentAccount: Overdraft limit exceeded");
            return;
        }
        balance -= amount;
    }
}
 
 
public class LAB2_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		person smith = new person("Smith", 30);
		person kathy = new person("Kathy", 28);
		 
		Acc smithAcc = new SavingsAccount(smith, 2000);
		Acc kathyAcc = new CurrentAccount(kathy, 3000, 1000);
		 
		smithAcc.deposit(2000);
		 
		kathyAcc.withdraw(2000);
		
		System.out.println(smithAcc);
		System.out.println(kathyAcc);
		}
	
}
		 


