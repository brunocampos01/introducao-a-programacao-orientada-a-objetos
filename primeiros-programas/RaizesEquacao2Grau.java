import java.util.Arrays;

public class RaizesEquacao2Grau {
    public static void main(String[] args) {
        System.out.println(Arrays.toString(raizesDaEquacao(2, 9, 2)));
        System.out.println(Arrays.toString(raizesDaEquacao(1, -2, 1)));
        System.out.println(Arrays.toString(raizesDaEquacao(1, 0, 1)));
    }

    // retorna as raizes reais (0, 1 ou 2 valores)
    public static double[] raizesDaEquacao(double a, double b, double c) {
        double delta = b * b - 4 * a * c;
        if (delta < 0) {
            return new double[0];
        }
        if (delta == 0) {
            return new double[] {-b / (2 * a)};
        }
        double x1 = (-b + Math.sqrt(delta)) / (2 * a);
        double x2 = (-b - Math.sqrt(delta)) / (2 * a);
        return new double[] {x1, x2};
    }
}
