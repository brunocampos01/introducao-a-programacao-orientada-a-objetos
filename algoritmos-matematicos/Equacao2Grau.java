public class Equacao2Grau {
    public static void main(String[] args) {
        // variaveis locais
        int a = (int) numeroAleatorio();
        int b = (int) numeroAleatorio();
        int c = (int) numeroAleatorio();

        // condicao para ser equacao do 2 grau: a != 0
        while (a == 0) {
            a = (int) numeroAleatorio();
        }
        System.out.println(a + "x^2 + " + b + "x + " + c + " = 0");

        // delta
        double delta = b * b - 4 * a * c;
        System.out.println("DELTA = " + delta);

        if (delta < 0) {
            System.out.println("NÃO tem raiz real");
        } else if (delta == 0) {
            double x = -b / (2.0 * a);
            System.out.println("1 raiz real (x1 = x2) = " + x);
        } else {
            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);
            System.out.println("2 raizes reais");
            System.out.println("x1 = " + x1);
            System.out.println("x2 = " + x2);
        }
    }

    // metodo para obter numeros aleatorios
    public static double numeroAleatorio() {
        return Math.random() * 10;
    }
}
