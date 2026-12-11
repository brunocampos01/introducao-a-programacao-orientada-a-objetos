/* MDC:
Calcular o MDC (máximo divisor comum) entre dois números:
public static int mdc(int numero1, int numero2)*/

public class MDC {
    public static void main(String[] args) {
        // testes
        System.out.println(mdc(36, 90)); // 18
        System.out.println(mdc(0, 7));   // 7
        System.out.println(mdc(-12, 8)); // 4
    }

    // algoritmo de Euclides
    public static int mdc(int numero1, int numero2) {
        numero1 = Math.abs(numero1);
        numero2 = Math.abs(numero2);
        while (numero2 != 0) {
            int resto = numero1 % numero2;
            numero1 = numero2;
            numero2 = resto;
        }
        return numero1;
    }
}
