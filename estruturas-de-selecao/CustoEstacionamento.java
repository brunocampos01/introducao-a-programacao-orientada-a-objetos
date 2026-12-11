public class CustoEstacionamento {
    public static void main(String[] args) {
        // testes
        System.out.println(custoEstacionamento(6, 30, 23, 0));  // 8.0 (teto)
        System.out.println(custoEstacionamento(6, 30, 9, 45));  // 2.5 (3h15 -> 1 hora extra iniciada)
        System.out.println(custoEstacionamento(10, 0, 12, 0));  // 2.0
    }

    // R$2 ate 3 horas; R$0,50 por hora (ou fracao) excedente; maximo R$8
    public static double custoEstacionamento(int horaEntrada, int minutoEntrada, int horaSaida, int minutoSaida) {
        // variaveis locais
        double totalPagar;
        int totalMinutos = (horaSaida * 60 + minutoSaida) - (horaEntrada * 60 + minutoEntrada);

        if (totalMinutos < 0) {
            throw new IllegalArgumentException("A saida deve ser depois da entrada");
        }

        if (totalMinutos <= 180) {
            totalPagar = 2;
        } else {
            int horasExtras = (int) Math.ceil((totalMinutos - 180) / 60.0);
            totalPagar = Math.min(2 + horasExtras * 0.5, 8);
        }
        return totalPagar;
    }
}
