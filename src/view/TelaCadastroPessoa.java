package view;

import controller.Sistema;
import model.Pessoa;
import util.ArquivoUtil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaCadastroPessoa extends JFrame {

    private JTextField campoId;
    private JTextField campoNome;
    private JTextField campoTelefone;
    private JTextField campoEmail;

    private JButton botaoCadastrar;

    public TelaCadastroPessoa() {

        setTitle("Cadastro de Pessoa");
        setSize(500, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();

        painel.setLayout(null);

        painel.setBackground(new Color(240, 240, 240));

        JLabel titulo = new JLabel(
                "CADASTRO DE PESSOA"
        );

        titulo.setFont(
                new Font("Arial", Font.BOLD, 22)
        );

        titulo.setBounds(110, 20, 300, 40);

        JLabel labelId = new JLabel("ID:");

        labelId.setBounds(50, 90, 100, 25);

        campoId = new JTextField();

        campoId.setBounds(160, 90, 220, 30);

        JLabel labelNome = new JLabel("Nome:");

        labelNome.setBounds(50, 140, 100, 25);

        campoNome = new JTextField();

        campoNome.setBounds(160, 140, 220, 30);

        JLabel labelTelefone = new JLabel("Telefone:");

        labelTelefone.setBounds(50, 190, 100, 25);

        campoTelefone = new JTextField();

        campoTelefone.setBounds(160, 190, 220, 30);

        JLabel labelEmail = new JLabel("Email:");

        labelEmail.setBounds(50, 240, 100, 25);

        campoEmail = new JTextField();

        campoEmail.setBounds(160, 240, 220, 30);

        botaoCadastrar =
                new JButton("Cadastrar");

        botaoCadastrar.setBounds(
                170,
                310,
                150,
                40
        );

        painel.add(titulo);

        painel.add(labelId);
        painel.add(campoId);

        painel.add(labelNome);
        painel.add(campoNome);

        painel.add(labelTelefone);
        painel.add(campoTelefone);

        painel.add(labelEmail);
        painel.add(campoEmail);

        painel.add(botaoCadastrar);

        add(painel);


        botaoCadastrar.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        cadastrarPessoa();
                    }
                }
        );
    }

    private void cadastrarPessoa() {

        try {

            if (
                    campoId.getText().isEmpty() ||
                            campoNome.getText().isEmpty() ||
                            campoTelefone.getText().isEmpty() ||
                            campoEmail.getText().isEmpty()
            ) {

                JOptionPane.showMessageDialog(
                        null,
                        "Preencha todos os campos."
                );

                return;
            }

            int id = Integer.parseInt(
                    campoId.getText()
            );

            if (id < 0) {

                JOptionPane.showMessageDialog(
                        null,
                        "O ID não pode ser negativo."
                );

                return;
            }

            String nome = campoNome.getText();

            String telefone =
                    campoTelefone.getText();

            String email =
                    campoEmail.getText();


            if (!email.contains("@")) {

                JOptionPane.showMessageDialog(
                        null,
                        "Email inválido."
                );

                return;
            }

            if (telefone.length() < 8) {

                JOptionPane.showMessageDialog(
                        null,
                        "Telefone inválido."
                );

                return;
            }

            Pessoa pessoa = new Pessoa(
                    id,
                    nome,
                    telefone,
                    email
            );


            Sistema.fila.enfileirar(pessoa);

            ArquivoUtil.salvarPessoa(pessoa);

            JOptionPane.showMessageDialog(
                    null,
                    "Pessoa cadastrada na fila!"
            );

            limparCampos();

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    null,
                    "O ID deve ser numérico."
            );

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Erro: " + e.getMessage()
            );
        }
    }

    private void limparCampos() {

        campoId.setText("");
        campoNome.setText("");
        campoTelefone.setText("");
        campoEmail.setText("");
    }
}