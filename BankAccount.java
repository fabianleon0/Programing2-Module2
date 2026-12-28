
public class BankAccount {

	private double balance;
	public BankAccount() 
	{
		balance = 0.00; 
		
	} 
	public void deposit(double amount) 
	{ 
		balance = balance + amount; 
		
	} 
	public void withdrawal(double amount) 
	{ 
		balance = balance - amount; 
		
	} 
	public double getBalance() 
	{ 
		return balance; 
		
	}
	public void setBalance(double amount)
	{ 
		balance = amount;
		
	}
}
