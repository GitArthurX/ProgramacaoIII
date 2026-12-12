import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao01 extends JFrame implements ActionListener {
    JButton fechar = new JButton("Fechar");

    public Questao01() {
        setTitle("Minha Janela");
        setSize(300, 100);
        setLayout(new FlowLayout());
        add(new JLabel("Bem-vindo!"));
        add(fechar);
        fechar.addActionListener(this);
    }

    public void actionPerformed(ActionEvent e) {
        dispose();
    }

    public static void main(String[] args) {
        new Questao01().setVisible(true);
    }
}