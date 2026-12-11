public class ATM {
	
	private boolean userAuthenticated;
	private int currentAccountNumber;
	private Screen screen;
	private Keypad keypad;
	private CashDispenser cashDispenser;
	private DepositSlot depositSlot;
	private BankDatabase bankDatabase;
	
	//constantes para as opcoes do menu
	private static final int BALANCE_INQUIRY = 1;
	private static final int WITHDRAWAL = 2;
	private static final int DEPOSIT = 3;
	private static final int EXIT = 4;
	
	//construtor padrao para inicializar as variaveis e criar os objetos
	public ATM() {
		userAuthenticated = false;
		currentAccountNumber = 0;
		screen = new Screen();
		keypad = new Keypad();
		cashDispenser = new CashDispenser();
		depositSlot = new DepositSlot();
		bankDatabase = new BankDatabase();
	}
	
	//inicia o ATM
	public void run() {
		while(true)
		{
			//faz loop enquanto usuario nao autenticado
			while(!userAuthenticated)
			{
				screen.displayMessageLine("\n-----------------------------------------------------");
				screen.displayMessageLine("Bem Vindo!");
				authenticateUser();		//autentica o usuario
			}
			
			performTransactions();		//o usuario esta autenticado
			userAuthenticated = false;	//reinicia a variavel
			currentAccountNumber = 0;	//reinicia a variavel
			screen.displayMessageLine("\n\n Obrigado.");
		}
	}
	
	//pega dados de login do usuario e verifica no banco de dados
	private void authenticateUser() {
		screen.displayMessageLine("Entre com o numero da conta: ");
		int accountNumber = keypad.getInput();	//atribui o q foi digitado na variavel accountNumber
		screen.displayMessageLine("Numero de PIN: ");
		int pin = keypad.getInput();
		
		//configura o userAuthenticated com um valor Booleano, passado pelo bankDatabase
		userAuthenticated = bankDatabase.authenticateUser( accountNumber, pin);
		
		//verifica se autenticacao esta OK
		if(userAuthenticated)
		{
			currentAccountNumber = accountNumber;	//salva a conta do usuario na variavel temporaria
		}
		else
		{
			screen.displayMessageLine("Numero da conta ou PIN invalidos. Por favor, tente novamente.");
		}
	}
	
	//exibir menu principal
	private void performTransactions() {
		Transaction currentTransaction = null; 	//armazena a transacao atual em processo
		boolean userExited = false;
		
		//faz o loop enquanto o usuario nao sair
		while(!userExited)
		{
			int mainMenuSelection = displayMainMenu();
			
			//decide como prosseguir
			switch(mainMenuSelection)
			{
			case BALANCE_INQUIRY:
			case WITHDRAWAL:
			case DEPOSIT:
			
			currentTransaction = createTransaction (mainMenuSelection);
			
			currentTransaction.execute();	//executar a transacao escolhida
			break;
			case EXIT:
				screen.displayMessageLine("\nSaindo do sistema...");
				userExited  = true;
				break;
			default:	//caso o usuario nao insira uma opcao valida
				screen.displayMessageLine("\nVoce nao inseriu uma opcao valida. Tente novamente.");
				break;
			}
		}
	}
	
	private int displayMainMenu() {
		screen.displayMessageLine("\n Menu principal");
		screen.displayMessageLine("\n1 - Ver saldo");
		screen.displayMessageLine("2 - Saque");
		screen.displayMessageLine("3 - Deposito");
		screen.displayMessageLine("4 - Sair");
		screen.displayMessageLine("\n Entre com uma escolha");
		return keypad.getInput();
	}
	
	//retorna o objeto da subclasse de Transaction escolhida
	private Transaction createTransaction( int type) {
		Transaction temp = null;	//variavel temporaria
		
		//determina que Transaction deve criar
		switch(type) {
		case BALANCE_INQUIRY:
			temp = new BalanceInquiry(currentAccountNumber, screen, bankDatabase);
			break;
		case WITHDRAWAL:
			temp = new Withdrawal(currentAccountNumber, screen, bankDatabase, keypad, cashDispenser);
			break;
		case DEPOSIT:
			temp = new Deposit(currentAccountNumber, screen, bankDatabase, keypad, depositSlot);
			break;
		}	
		return temp;
	}
}
