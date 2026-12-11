public class AnoBissexto {
    public static void main(String[] args) {
        System.out.println(ehBissexto(2014)); // false
        System.out.println(ehBissexto(2012)); // true
        System.out.println(ehBissexto(1900)); // false
        System.out.println(ehBissexto(2000)); // true
    }

    // regra gregoriana: divisivel por 4 e nao por 100, ou divisivel por 400
    public static boolean ehBissexto(int ano) {
        return (ano % 4 == 0 && ano % 100 != 0) || ano % 400 == 0;
    }

}
