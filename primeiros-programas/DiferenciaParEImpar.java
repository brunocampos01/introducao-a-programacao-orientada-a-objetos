/*
2. Leia n numeros inteiros e, em seguida, escreva quantos sao pares e quantos sao impares.*/

public class DiferenciaParEImpar {
    public static void main(String[] args) {
        int pares = 0;
        int impares = 0;

        for (int x = 1; x <= 10; x++) { // le os numeros
            if (x % 2 == 0) {
                pares++;
            } else {
                impares++;
            }
        }
        System.out.printf("pares: %d%n", pares);
        System.out.printf("impares: %d%n", impares);
    }

}
