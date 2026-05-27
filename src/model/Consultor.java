package model;

public class Consultor extends Usuario {

    public Consultor(int id, String nomeUsuario, String senha) {
        super(id, nomeUsuario, senha);
    }

    @Override
    public void mostrarMenu() {
        System.out.println("Menu do Consultor");
        System.out.println("1 - Visualizar fila");
        System.out.println("2 - Consultar pessoas");
    }
}