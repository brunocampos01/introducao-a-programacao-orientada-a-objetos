public class ValoresDistintos {
    public static void main(String[] args) {
        // testes
        System.out.println(numeroDeValoresDistintos(10, 10, 10, 10)); // 1 distinto
        System.out.println(numeroDeValoresDistintos(9, 10, 11, 5));   // 4 distintos
        System.out.println(numeroDeValoresDistintos(11, 8, 10, 10));  // 3 distintos
        System.out.println(numeroDeValoresDistintos(11, 10, 10, 10)); // 2 distintos
        System.out.println(numeroDeValoresDistintos(1, 2, 3, 1));     // 3 distintos
    }

    public static String numeroDeValoresDistintos(int v1, int v2, int v3, int v4) {
        // cada valor conta se nao for igual a nenhum valor anterior
        int distintos = 1;
        if (v2 != v1) {
            distintos++;
        }
        if (v3 != v1 && v3 != v2) {
            distintos++;
        }
        if (v4 != v1 && v4 != v2 && v4 != v3) {
            distintos++;
        }

        if (distintos == 1) {
            return "Os 4 números são iguais, ou seja, 1 número distinto";
        }
        return "Entre os 4 números, " + distintos + " números distintos";
    }

}
