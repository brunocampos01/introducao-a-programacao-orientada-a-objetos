import java.util.Calendar;

public class Idade {
    public static void main(String[] args) {
        // testes
        System.out.println(idade(2, 7, 1990));
    }

    public static int idade(int diaNasc, int mesNasc, int anoNasc) {
        // data atual - data nasc = idade
        Calendar hoje = Calendar.getInstance();
        int dia = hoje.get(Calendar.DAY_OF_MONTH);
        int mes = hoje.get(Calendar.MONTH) + 1;
        int ano = hoje.get(Calendar.YEAR);

        System.out.println("Hoje = " + dia + "/" + mes + "/" + ano);
        int idade = ano - anoNasc;

        // ainda nao fez aniversario neste ano
        if (mes < mesNasc || (mes == mesNasc && dia < diaNasc)) {
            idade--;
        }
        return idade;
    }
}
