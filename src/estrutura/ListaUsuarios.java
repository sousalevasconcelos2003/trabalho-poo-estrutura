package estrutura;

import model.Usuario;

public class ListaUsuarios {

    private NoUsuario inicio;

    public ListaUsuarios() {
        this.inicio = null;
    }

    public void adicionarUsuario(Usuario usuario) {

        NoUsuario novo = new NoUsuario(usuario);

        if (inicio == null) {
            inicio = novo;
        } else {

            NoUsuario atual = inicio;

            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }

            atual.setProximo(novo);
        }
    }

    public Usuario realizarLogin(String nomeUsuario, String senha) {

        NoUsuario atual = inicio;

        while (atual != null) {

            Usuario usuario = atual.getUsuario();

            if (usuario.realizarLogin(nomeUsuario, senha)) {
                return usuario;
            }

            atual = atual.getProximo();
        }

        return null;
    }

    public String listarUsuarios() {

        if (inicio == null) {
            return "Nenhum usuário cadastrado.";
        }

        StringBuilder lista = new StringBuilder();

        NoUsuario atual = inicio;

        while (atual != null) {

            lista.append(atual.getUsuario().getNomeUsuario())
                    .append("\n");

            atual = atual.getProximo();
        }

        return lista.toString();
    }
}