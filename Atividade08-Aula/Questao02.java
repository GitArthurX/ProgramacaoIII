import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao02 extends JFrame implements ActionListener {
    JTextField usuario = new JTextField();
    JPasswordField senha = new JPasswordField();
    JButton entrar = new JButton("Entrar");

    public Questao02() {
        setTitle("Login");
        setSize(300, 120);
        setLayout(new GridLayout(3, 2));
        add(new JLabel("Usuario"));
        add(usuario);
        add(new JLabel("Senha"));
        add(senha);
        add(new JPanel());
        add(entrar);
        entrar.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public void actionPerformed(ActionEvent e) {
        JOptionPane.showMessageDialog(null, "Bem-vindo, " + usuario.getText() + "!");
    }

    public static void main(String[] args) {
        new Questao02().setVisible(true);
    }
}