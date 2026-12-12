import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao07 extends JFrame implements ActionListener {
    JTextField t1 = new JTextField(30);
    JMenuItem novo = new JMenuItem("Novo");
    JMenuItem abrir1 = new JMenuItem("Documento 1");
    JMenuItem abrir2 = new JMenuItem("Documento 2");
    JMenuItem sair = new JMenuItem("Sair");
    JMenuItem sobre = new JMenuItem("Sobre");

    public Questao07() {
        setTitle("Menu");
        setSize(400, 200);
        setLayout(new FlowLayout());
        add(t1);

        JMenuBar barra = new JMenuBar();
        JMenu arquivo = new JMenu("Arquivo");
        JMenu abrir = new JMenu("Abrir");
        JMenu ajuda = new JMenu("Ajuda");

        abrir.add(abrir1);
        abrir.add(abrir2);
        arquivo.add(novo);
        arquivo.add(abrir);
        arquivo.add(sair);
        ajuda.add(sobre);
        barra.add(arquivo);
        barra.add(ajuda);
        setJMenuBar(barra);

        novo.addActionListener(this);
        abrir1.addActionListener(this);
        abrir2.addActionListener(this);
        sair.addActionListener(this);
        sobre.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == sair) {
            if (JOptionPane.showConfirmDialog(null, "Deseja sair?") == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        } else {
            t1.setText("Escolhido: " + ((JMenuItem) e.getSource()).getText());
        }
    }

    public static void main(String[] args) {
        new Questao07().setVisible(true);
    }
}