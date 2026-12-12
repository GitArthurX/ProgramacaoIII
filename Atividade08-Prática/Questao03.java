import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao03 extends JFrame implements ActionListener {
    JTextField n1 = new JTextField();
    JTextField n2 = new JTextField();
    String[] opcoes = {"Somar", "Subtrair", "Multiplicar", "Dividir"};
    JComboBox<String> operacao = new JComboBox<>(opcoes);
    JCheckBox mostrarPane = new JCheckBox("Mostrar em JOptionPane");
    JButton calcular = new JButton("Calcular");
    JLabel resultado = new JLabel("Resultado:");

    public Questao03() {
        setTitle("Calculadora");
        setSize(350, 150);
        setLayout(new GridLayout(3, 2));
        add(n1);
        add(n2);
        add(operacao);
        add(mostrarPane);
        add(calcular);
        add(resultado);
        calcular.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        try {
            double a = Double.parseDouble(n1.getText());
            double b = Double.parseDouble(n2.getText());
            double r = 0;

            switch (operacao.getSelectedIndex()) {
                case 0: r = a + b; break;
                case 1: r = a - b; break;
                case 2: r = a * b; break;
                case 3:
                    if (b == 0) {
                        resultado.setText("Erro: divisao por zero");
                        return;
                    }
                    r = a / b;
                    break;
            }

            if (mostrarPane.isSelected()) {
                JOptionPane.showMessageDialog(null, "Resultado: " + r);
            } else {
                resultado.setText("Resultado: " + r);
            }
        } catch (NumberFormatException erro) {
            resultado.setText("Erro: digite numeros validos");
        }
    }

    public static void main(String[] args) {
        new Questao03().setVisible(true);
    }
}