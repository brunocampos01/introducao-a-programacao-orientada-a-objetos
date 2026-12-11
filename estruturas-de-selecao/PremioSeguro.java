public class PremioSeguro {
    public static void main(String[] args) {
        // testes
        System.out.println(premio(Math.random() * 100, 'a', true, true));
        System.out.println(premio(10000, 'b', true, true));
        System.out.println(premio(10000, 'c', true, false));
        System.out.println(premio(10000, 'a', false, false));
    }

    public static double premio(double valorVeiculo, char classeDesconto,
                                boolean ehCarroNacional, boolean temMais24Anos) {

        double valorPremio = 0;

        System.out.println("O valor do veiculo é:" + valorVeiculo);
        if (temMais24Anos) {
            if (ehCarroNacional) {
                if (classeDesconto == 'a') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.1 + valorVeiculo * 0.3;
                } else if (classeDesconto == 'b') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.1 + valorVeiculo * 0.2;
                } else if (classeDesconto == 'c') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.1 + valorVeiculo * 0.1;
                }
            } else {
                if (classeDesconto == 'a') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.1 + valorVeiculo * 0.3;
                } else if (classeDesconto == 'b') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.1 + valorVeiculo * 0.2;
                } else if (classeDesconto == 'c') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.1 + valorVeiculo * 0.1;
                }
            }
        } else {
            if (ehCarroNacional) {
                if (classeDesconto == 'a') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.3;
                } else if (classeDesconto == 'b') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.2;
                } else if (classeDesconto == 'c') {
                    valorPremio = valorVeiculo * 0.1 + valorVeiculo * 0.1;
                }
            } else {
                if (classeDesconto == 'a') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.3;
                } else if (classeDesconto == 'b') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.2;
                } else if (classeDesconto == 'c') {
                    valorPremio = valorVeiculo * 0.15 + valorVeiculo * 0.1;
                }
            }
        }
        return valorPremio;
    }
}
