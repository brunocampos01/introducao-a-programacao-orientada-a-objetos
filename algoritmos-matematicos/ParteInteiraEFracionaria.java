public class ParteInteiraEFracionaria{

	public static void main(String[] args) {	
		// variaveis locais
		double n = gerador(); 
		int parteInteira = (int) n;
		double fracao = n - parteInteira;   

		System.out.println("numero gerado: " +n);
		System.out.println("parte INTEIRA: " +parteInteira);
		System.out.println("parte FRACIONARIA: " +fracao);
	}
	
	// metodos
	public static double gerador(){
		double aleatorio = Math.random()*10;
		return aleatorio;
	}

}
