public class ProximoPrimo {
    public static void main(String[] args) {
        // testes
        System.out.println(proximoPrimo(7));  // 11
        System.out.println(proximoPrimo(23)); // 29
        System.out.println(proximoPrimo(1));  // 2
    }

    // retorna o menor numero primo maior que n
    public static int proximoPrimo(int n) {
        int candidato = n + 1;
        while (!ehPrimo(candidato)) {
            candidato++;
        }
        return candidato;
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
