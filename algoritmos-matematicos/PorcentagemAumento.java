public class PorcentagemAumento {
    public static void main(String[] args) {

        // variaveis locais
        double salario = randomSalario();
        double aumento = salario * 0.25;
        double novoSalario = salario + aumento;

        System.out.println("Salario atual: " + salario);
        System.out.println("Salario com reajuste: " + novoSalario);
    }

    // metodos
    public static double randomSalario() {
        return Math.random() * 1000;
    }

}
