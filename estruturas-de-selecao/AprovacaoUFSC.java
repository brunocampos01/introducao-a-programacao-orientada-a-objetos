public class AprovacaoUFSC {
    public static void main(String[] args) {
        // testes
        System.out.println(media(9.2, 7.25, 5.75));
        System.out.println(media(5.0, 4.0, 6.0));
        System.out.println(media(9.2, 6.58, 9.8));
    }

    // media ponderada (pesos 2, 3 e 5) arredondada para o 0.5 mais proximo
    public static double media(double nota1, double nota2, double nota3) {
        // variaveis locais
        double media = (nota1 * 2 + nota2 * 3 + nota3 * 5) / 10;
        int parteInteira = (int) media;
        double parteFracionaria = media - parteInteira;

        if (parteFracionaria < 0.25) {
            return parteInteira;
        } else if (parteFracionaria < 0.75) {
            return parteInteira + 0.5;
        } else {
            return parteInteira + 1;
        }
    }
}
