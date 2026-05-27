package view;

import controller.Sistema;
import model.Pessoa;

import util.ArquivoUtil;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaFila extends JFrame {

    private JTextArea areaFila;

    private JButton botaoAtualizar;
    private JButton botaoAtender;

    public TelaFila() {

        setTitle("Fila de Atendimento");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();

        painel.setLayout(null);

        painel.setBackground(new Color(240, 240, 240));


        JLabel titulo = new JLabel(
                "FILA DE ATENDIMENTO"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 24)
        );

        titulo.setBounds(140, 20, 350, 40);

        areaFila = new JTextArea();

        areaFila.setEditable(false);

        areaFila.setFont(
                new Font("Monospaced", Font.PLAIN, 14)
        );

        JScrollPane scroll =
                new JScrollPane(areaFila);

        scroll.setBounds(50, 90, 480, 250);

        botaoAtualizar =
                new JButton("Atualizar Fila");

        botaoAtualizar.setBounds(
                110,
                380,
                150,
                40
        );

        botaoAtender =
                new JButton("Realizar Atendimento");

        botaoAtender.setBounds(
                310,
                380,
                180,
                40
        );


        painel.add(titulo);

        painel.add(scroll);

        painel.add(botaoAtualizar);

        painel.add(botaoAtender);

        add(painel);


        atualizarFila();

        botaoAtualizar.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        atualizarFila();
                    }
                }
        );

        botaoAtender.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        realizarAtendimento();
                    }
                }
        );
    }

    private void atualizarFila() {

        areaFila.setText(
                Sistema.fila.visualizarFila()
        );
    }

    private void realizarAtendimento() {

        Pessoa atendida =
                Sistema.fila.desenfileirar();

        if (atendida != null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Pessoa atendida:\n\n" + atendida
            );

            ArquivoUtil.reescreverFila(
                    Sistema.fila.visualizarFilaArquivo()
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Fila vazia."
            );
        }


        atualizarFila();
    }
}