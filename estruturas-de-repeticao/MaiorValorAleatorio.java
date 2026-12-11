/*Maior valor aleatório:
Obter o maior valor dentre m valores gerados aleatoriamente no intervalo [1,n]:
public static int maiorValor(int numValores, int n)*/

public class MaiorValorAleatorio {
    public static void main(String[] args) {
        // teste
        System.out.println("\nO maior valor é = " + maiorValor(5, 15));
    }

    public static int maiorValor(int numValores, int n) {
        int maior = 0;
        System.out.print("Foram gerados os números = ");
        for (int i = 1; i <= numValores; i++) {
            int num = (int) (Math.random() * n) + 1; // intervalo [1, n]
            System.out.print(num + " | ");
            maior = Math.max(maior, num);
        }
        return maior;
    }

}
