public class Palindromo {
    public static void main(String[] args) {
        System.out.println(ehPalindromo(5555));  // true
        System.out.println(ehPalindromo(5885));  // true
        System.out.println(ehPalindromo(2088));  // false
        System.out.println(ehPalindromo(5353));  // false
        System.out.println(ehPalindromo(34543)); // true
        System.out.println(ehPalindromo(7));     // true
    }

    // funciona para qualquer quantidade de digitos: compara o numero com ele invertido
    public static boolean ehPalindromo(int numero) {
        if (numero < 0) {
            return false;
        }
        int invertido = 0;
        int resto = numero;

        while (resto > 0) {
            invertido = invertido * 10 + resto % 10;
            resto /= 10;
        }
        return invertido == numero;
    }

}
