public class ConceitoMedia {
    public static void main(String[] args) {
        // testes
        System.out.println(conceito(5, 8, 10));
        System.out.println(conceito(9, 8, 10));
        System.out.println(conceito(5, 2, 5));
        System.out.println(conceito(7, 7, 7));
    }

    public static String conceito(double nota1, double nota2, double nota3) {
        double media = (nota1 + nota2 + nota3) / 3;

        if (media >= 9) {
            return "conceito: otimo";
        } else if (media >= 7.5) {
            return "conceito: bom";
        } else if (media >= 6) {
            return "conceito: satisfatorio";
        } else {
            return "conceito: insuficiente";
        }
    }
}
