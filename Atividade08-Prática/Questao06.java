import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class Questao06 extends JFrame implements ItemListener {
    JLabel texto = new JLabel("O rato roeu");
    JCheckBox negrito = new JCheckBox("Negrito");
    JCheckBox italico = new JCheckBox("Italico");
    JRadioButton pequeno = new JRadioButton("Pequeno");
    JRadioButton medio = new JRadioButton("Medio", true);
    JRadioButton grande = new JRadioButton("Grande");
    ButtonGroup grupo = new ButtonGroup();

    public Questao06() {
        setTitle("Preferencias");
        setSize(450, 120);
        setLayout(new FlowLayout());
        grupo.add(pequeno);
        grupo.add(medio);
        grupo.add(grande);
        add(texto);
        add(negrito);
        add(italico);
        add(pequeno);
        add(medio);
        add(grande);
        negrito.addItemListener(this);
        italico.addItemListener(this);
        pequeno.addItemListener(this);
        medio.addItemListener(this);
        grande.addItemListener(this);
        atualizar();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    void atualizar() {
        int estilo = Font.PLAIN;
        if (negrito.isSelected()) {
            estilo = estilo + Font.BOLD;
        }
        if (italico.isSelected()) {
            estilo = estilo + Font.ITALIC;
        }

        int tamanho = 16;
        if (pequeno.isSelected()) {
            tamanho = 12;
        } else if (grande.isSelected()) {
            tamanho = 24;
        }

        texto.setFont(new Font("Arial", estilo, tamanho));
    }

    public void itemStateChanged(ItemEvent e) {
        atualizar();
    }

    public static void main(String[] args) {
        new Questao06().setVisible(true);
    }
}