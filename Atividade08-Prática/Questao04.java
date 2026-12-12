import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao04 extends JFrame implements ActionListener {
    int valor = 0;
    JLabel label = new JLabel("0");
    JButton mais = new JButton("+1");
    JButton menos = new JButton("-1");
    JButton zerar = new JButton("Zerar");

    public Questao04() {
        setTitle("Contador");
        setSize(300, 100);
        setLayout(new FlowLayout());
        add(label);
        add(mais);
        add(menos);
        add(zerar);
        mais.addActionListener(this);
        menos.addActionListener(this);
        zerar.addActionListener(this);
        menos.setEnabled(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == mais) {
            valor++;
        } else if (e.getSource() == menos) {
            valor--;
        } else {
            valor = 0;
        }
        label.setText("" + valor);
        menos.setEnabled(valor > 0);
    }

    public static void main(String[] args) {
        new Questao04().setVisible(true);
    }
}