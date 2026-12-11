/*
exibindo caixas de dialogos
 */
import javax.swing.JOptionPane;

public class ExemploJOptionPane {
    public static void main(String[] args) {
        // caixa de dialogo para inserir uma string
        String name = JOptionPane.showInputDialog("Quem é você?");

        // cria a mensagem
        String mensagem = String.format("Bem-vindo, %s, ao curso de JAVA", name);

        // exibe a mensagem
        JOptionPane.showMessageDialog(null, mensagem);
    }

}
