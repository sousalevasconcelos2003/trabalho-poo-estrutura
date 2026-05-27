package view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaAdministrador extends JFrame {

    private JButton botaoCadastrarPessoa;
    private JButton botaoFila;

    public TelaAdministrador() {

        setTitle("Administrador");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();

        painel.setLayout(null);

        painel.setBackground(new Color(240, 240, 240));

        JLabel titulo = new JLabel(
                "MENU DO ADMINISTRADOR"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        titulo.setBounds(80, 30, 350, 40);

        botaoCadastrarPessoa =
                new JButton("Cadastrar Pessoa");

        botaoCadastrarPessoa.setBounds(
                130,
                120,
                220,
                40
        );

        botaoFila =
                new JButton("Visualizar Fila");

        botaoFila.setBounds(
                130,
                190,
                220,
                40
        );

        painel.add(titulo);

        painel.add(botaoCadastrarPessoa);

        painel.add(botaoFila);

        add(painel);

        botaoCadastrarPessoa.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        TelaCadastroPessoa tela =
                                new TelaCadastroPessoa();

                        tela.setVisible(true);
                    }
                }
        );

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