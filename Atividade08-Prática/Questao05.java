import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao05 extends JFrame implements ActionListener {
    JTextField nome = new JTextField();
    JTextField email = new JTextField();
    JTextField telefone = new JTextField();
    JButton salvar = new JButton("Salvar");
    JButton limpar = new JButton("Limpar");

    public Questao05() {
        setTitle("Cadastro");
        setSize(350, 170);

        JPanel campos = new JPanel(new GridLayout(3, 2));
        campos.add(new JLabel("Nome"));
        campos.add(nome);
        campos.add(new JLabel("E-mail"));
        campos.add(email);
        campos.add(new JLabel("Telefone"));
        campos.add(telefone);

        JPanel botoes = new JPanel(new FlowLayout());
        botoes.add(salvar);
        botoes.add(limpar);

        add(campos, BorderLayout.CENTER);
        add(botoes, BorderLayout.SOUTH);

        salvar.addActionListener(this);
        limpar.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == salvar) {
            JOptionPane.showMessageDialog(null, "Nome: " + nome.getText() + "\nE-mail: " + email.getText() + "\nTelefone: " + telefone.getText());
        } else {
            nome.setText("");
            email.setText("");
            telefone.setText("");
        }
    }

    public static void main(String[] args) {
        new Questao05().setVisible(true);
    }
}