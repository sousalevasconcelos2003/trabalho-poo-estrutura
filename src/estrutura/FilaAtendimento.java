package estrutura;

import model.Pessoa;

public class FilaAtendimento {

    private NoPessoa inicio;
    private NoPessoa fim;

    public FilaAtendimento() {
        this.inicio = null;
        this.fim = null;
    }

    public void enfileirar(Pessoa pessoa) {

        NoPessoa novo = new NoPessoa(pessoa);

        if (inicio == null) {
            inicio = novo;
            fim = novo;
        } else {
            fim.setProximo(novo);
            fim = novo;
        }
    }

    public Pessoa desenfileirar() {

        if (inicio == null) {
            return null;
        }

        Pessoa pessoaRemovida = inicio.getPessoa();
        inicio = inicio.getProximo();

        if (inicio == null) {
            fim = null;
        }

        return pessoaRemovida;
    }

    public String visualizarFila() {

        if (inicio == null) {
            return "Fila vazia.";
        }

        StringBuilder fila = new StringBuilder();

        NoPessoa atual = inicio;

        while (atual != null) {
            fila.append(atual.getPessoa())
                    .append("\n-----------------\n");

            atual = atual.getProximo();
        }

        return fila.toString();
    }

    public boolean estaVazia() {
        return inicio == null;
    }

    public String visualizarFilaArquivo() {

        StringBuilder sb = new StringBuilder();

        NoPessoa atual = inicio;

        while (atual != null) {

            Pessoa p = atual.getPessoa();

            sb.append(
                    p.getId() + ";" +
                            p.getNome() + ";" +
                            p.getTelefone() + ";" +
                            p.getEmail()
            );

            sb.append("\n");

            atual = atual.getProximo();
        }

        return sb.toString();
    }
}