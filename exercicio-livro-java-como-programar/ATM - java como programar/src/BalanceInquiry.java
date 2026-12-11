
public class BalanceInquiry extends Transaction{
	//construtor padrao
	public BalanceInquiry (int userAccountNumber, Screen atmScreen, BankDatabase atmBankDatabase)
	{
		super(userAccountNumber, atmScreen, atmBankDatabase);
	}
	
	@Override
	public void execute()
	{
		//obtem as referencias do banco de dados, tela e saldos
		BankDatabase bankDatabase = getBankDatabase();
		Screen screen = getScreen();
		double availableBalance = bankDatabase.getAvailableBalance(getAccountNumber());		
		double totalBalance = bankDatabase.getTotalBalance(getAccountNumber());
		
		screen.displayMessageLine("\nInformacoes da conta");
		screen.displayMessage("\nSaldo disponivel:");
		screen.displayDollarAmount(availableBalance);
		screen.displayMessage("\nSaldo total:");
		screen.displayDollarAmount(totalBalance);
		screen.displayMessageLine("");
	}

}
