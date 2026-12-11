public class Casting {
    // converte um double para short (pode perder informacao: overflow)
    public static void main(String[] args) {
        // variaveis locais
        double a = 2147483;
        short b = (short) a;
        // sempre entre parenteses

        System.out.println("double = " + a);
        System.out.println("short = " + b);
    }
}
