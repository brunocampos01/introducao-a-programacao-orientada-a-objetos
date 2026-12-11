/*Verificar se um número é regular:
Um número é dito regular se sua decomposição em fatores 
primos apresenta apenas potências de 2, 3 e 5. Por exemplo, 
o número 60 é um número regular  uma vez que:
60 = 2²×3×5
Verifique, então, se um dado número é ou não regular.
public static boolean ehRegular(int n)*/

public class NumeroRegular {
    public static void main(String[] args) {
        //testes
        System.out.println(ehRegular(60)); // true
        System.out.println(ehRegular(20)); // true
        System.out.println(ehRegular(5));  // true
        System.out.println(ehRegular(30)); // true
        System.out.println(ehRegular(14)); // false (7 e primo)
    }

    public static boolean ehRegular(int n) {
        if (n < 1) {
            return false;
        }
        // remove todos os fatores 2, 3 e 5; se sobrar 1, o numero e regular
        while (n % 2 == 0) {
            n = n / 2;
        }
        while (n % 3 == 0) {
            n = n / 3;
        }
        while (n % 5 == 0) {
            n = n / 5;
        }
        return n == 1;
    }
}
