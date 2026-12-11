public class ConversaoCmParaPol {
    public static void main(String[] args) {
        System.out.println("1 cm = " + conversaoParaPol(1) + " polegadas");
        System.out.println("10.1 cm = " + conversaoParaPol(10.1) + " polegadas");
        System.out.println("2.54 cm = " + conversaoParaPol(2.54) + " polegadas");
    }

    // metodo que faz a conversao de cm para pol (1 pol = 2.54 cm)
    public static double conversaoParaPol(double cm) {
        return cm / 2.54;
    }
}
