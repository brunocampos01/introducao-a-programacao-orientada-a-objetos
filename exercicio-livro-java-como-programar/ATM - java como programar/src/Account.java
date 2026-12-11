
public class Account {
	
	private int accountNumber;
	private int pin;
	private double availableBalance;
	private double totalBalance;
	
	//construtor padrao
	public Account( int theAccount, int thePin, double theAvailableBalance, double theTotalBalance)
	{
		accountNumber = theAccount;
		pin = thePin;
		availableBalance = theAvailableBalance;
		totalBalance = theTotalBalance;
	}
	
	//verifica se o PIN esta correto
	public boolean validatePin( int userPIN)
	{
		return userPIN == pin;
	}
	
	public double getAvailableBalance()
	{
		return availableBalance;
	}
	
	public double getTotalBalance()
	{
		return totalBalance;
	}
	
	public int getAccountNumber()
	{
		return accountNumber;
	}

	public void credit (double amount)
	{
		totalBalance += amount;
	}
	
	public void debit (double amount)
	{
		availableBalance -= amount;
		totalBalance -= amount;
	}
	
}
