package view;

import controller.Sistema;
import model.Administrador;
import model.Consultor;
import model.Usuario;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaLogin extends JFrame {

    private JTextField campoUsuario;
    private JPasswordField campoSenha;
    private JButton botaoLogin;

    public TelaLogin() {

        setTitle("Sistema de Atendimento");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel painel = new JPanel();

        painel.setLayout(null);

        painel.setBackground(new Color(240, 240, 240));

        JLabel titulo = new JLabel(
                "SISTEMA DE ATENDIMENTO"
        );

        titulo.setBounds(70, 20, 300, 30);

        titulo.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        JLabel labelUsuario =
                new JLabel("Usuário:");

        labelUsuario.setBounds(50, 80, 100, 25);

        campoUsuario =
                new JTextField();

        campoUsuario.setBounds(150, 80, 200, 25);

        JLabel labelSenha =
                new JLabel("Senha:");

        labelSenha.setBounds(50, 130, 100, 25);

        campoSenha =
                new JPasswordField();

        campoSenha.setBounds(150, 130, 200, 25);

        botaoLogin =
                new JButton("Entrar");

        botaoLogin.setBounds(150, 190, 120, 35);

        painel.add(titulo);

        painel.add(labelUsuario);
        painel.add(campoUsuario);

        painel.add(labelSenha);
        painel.add(campoSenha);

        painel.add(botaoLogin);

        add(painel);

        Sistema.listaUsuarios.adicionarUsuario(
                new Administrador(1, "admin", "123")
        );

        Sistema.listaUsuarios.adicionarUsuario(
                new Consultor(2, "consultor", "123")
        );

        botaoLogin.addActionListener(
                new ActionListener() {

                    @Override
                    public void actionPerformed(ActionEvent e) {

                        realizarLogin();
                    }
                }
        );
    }

    private void realizarLogin() {

        String usuario =
                campoUsuario.getText();

        String senha =
                new String(campoSenha.getPassword());

        Usuario usuarioLogado =
                Sistema.listaUsuarios.realizarLogin(
                        usuario,
                        senha
                );

        if (usuarioLogado != null) {

            JOptionPane.showMessageDialog(
                    null,
                    "Login realizado com sucesso!"
            );

            if (usuarioLogado instanceof Administrador) {

                TelaAdministrador telaAdmin =
                        new TelaAdministrador();

                telaAdmin.setVisible(true);

            } else if (usuarioLogado instanceof Consultor) {

                TelaConsultor telaConsultor =
                        new TelaConsultor();

                telaConsultor.setVisible(true);
            }

            dispose();

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "Usuário ou senha inválidos."
            );
        }
    }
}