package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaConsultor extends JFrame {

    private JButton botaoFila;

    public TelaConsultor() {

        setTitle("Consultor");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();

        painel.setLayout(null);

        painel.setBackground(new Color(240, 240, 240));

        JLabel titulo = new JLabel(
                "MENU DO CONSULTOR"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        titulo.setBounds(90, 30, 300, 40);


        botaoFila =
                new JButton("Visualizar Fila");

        botaoFila.setBounds(
                120,
                120,
                200,
                40
        );

        painel.add(titulo);

        painel.add(botaoFila);

        add(painel);


        botaoFila.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        TelaFila telaFila =
                                new TelaFila();

                        telaFila.setVisible(true);
                    }
                }
        );
    }
}