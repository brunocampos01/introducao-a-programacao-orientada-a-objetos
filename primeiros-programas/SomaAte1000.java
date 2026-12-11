/*
Imprima a soma de 1 ate 1000. 
 */

public class SomaAte1000 {
    public static void main(String[] args) {
        int soma = 0;

        for (int x = 1; x <= 1000; x++) {
            soma += x;
        }
        System.out.println(soma); // 500500
    }
}
