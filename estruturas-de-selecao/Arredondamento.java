import java.math.BigDecimal;
import java.math.RoundingMode;

public class Arredondamento {
    public static void main(String[] args) {
        // testes
        System.out.println(arredonda(5.1234, 2));
        System.out.println(arredonda(5.5234, 2));
        System.out.println(arredonda(5.490234, 2));
        System.out.println(arredonda(5.490234, 0));
    }

    public static String arredonda(double valor, int numeroCasasDecimais) {
        BigDecimal valorArr = BigDecimal.valueOf(valor).setScale(numeroCasasDecimais, RoundingMode.HALF_UP);
        return "O valor " + valor + " arredondado é: " + valorArr;
    }
}
