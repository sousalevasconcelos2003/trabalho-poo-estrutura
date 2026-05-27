package model;

public class Administrador extends Usuario {

    public Administrador(int id, String nomeUsuario, String senha) {
        super(id, nomeUsuario, senha);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menu do Administrador");
        System.out.println("1 - Cadastrar usuário");
        System.out.println("2 - Cadastrar pessoa");
        System.out.println("3 - Visualizar fila");
        System.out.println("4 - Realizar atendimento");
    }
}