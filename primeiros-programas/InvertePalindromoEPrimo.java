/*
7. Crie uma classe para guardar um numero inteiro positivo n com os seguintes metodos:
- inv(n): inverte a ordem dos digitos de n. Exemplo: inv(782) = 287.
- palindromo(n): verifica se n e ou nao palindromo, ou seja, se inv(n) == n. Exemplos de palindromos:
  34543, 1, 99.
- primo(n): verifica se n e primo, ou seja, que tem apenas dois divisores diferentes (1 e ele mesmo).
  Exemplos de primos: 2, 3, 5, ..., 577, ..., 997.
 */
public class InvertePalindromoEPrimo {
    public static void main(String[] args) {
        System.out.println(inverteNumero(7631)); // 1367
        System.out.println(palindromo(3113));    // true
        System.out.println(palindromo(34543));   // true
        System.out.println(palindromo(782));     // false
        System.out.println(primo(30));           // false
        System.out.println(primo(997));          // true
    }

    // 1º método - inverteNumero
    public static int inverteNumero(int n) {
        int i = 0;

        while (n > 0) {
            i *= 10;
            i += (n % 10);
            n /= 10;
        }
        return i;
    }

    // 2º método - palindromo (funciona para qualquer quantidade de digitos)
    public static boolean palindromo(int numero) {
        return inverteNumero(numero) == numero;
    }

    // 3º método - primo
    public static boolean primo(int x) {
        if (x < 2) {
            return false;
        }
        for (int a = 2; a * a <= x; a++) {
            if (x % a == 0) {
                return false;
            }
        }
        return true;
    }
}
