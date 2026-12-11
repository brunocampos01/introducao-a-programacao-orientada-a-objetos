import java.util.Calendar;

public class MostraDiaMesAnoHoraMin {
    public static void main(String[] nomeDaVariavel) {
        // variaveis locais
        int dia;
        int mes;
        int ano;
        int hora;
        int min;
        
        Calendar c = Calendar.getInstance();
        dia = c.get(Calendar.DAY_OF_MONTH);
        mes = c.get(Calendar.MONTH) + 1;
        ano = c.get(Calendar.YEAR);
        hora = c.get(Calendar.HOUR_OF_DAY);
        min = c.get(Calendar.MINUTE);
        System.out.println("Data Atual: " + dia + "/" + mes + "/" + ano);
        System.out.printf("Hora Atual: %02d:%02d%n", hora, min);
    }
}
