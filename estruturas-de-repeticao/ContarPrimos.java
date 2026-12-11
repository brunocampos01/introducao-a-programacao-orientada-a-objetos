/*Contar Primos:
Contar quantos números primos há no intervalo [x, y] (inclusive):
public static int qtdadeNumerosPrimos(int x, int y)*/

public class ContarPrimos {
    public static void main(String[] args) {
        // testes
        System.out.println(qtdadeNumerosPrimos(2, 5));   // 3 (2, 3, 5)
        System.out.println(qtdadeNumerosPrimos(1, 100)); // 25
    }

    public static int qtdadeNumerosPrimos(int x, int y) {
        int cont = 0;

        // estrutura de repeticao: percorre o intervalo
        for (int i = x; i <= y; i++) {
            if (ehPrimo(i)) {
                cont++;
            }
        }
        return cont;
    }

    public static boolean ehPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }
}
