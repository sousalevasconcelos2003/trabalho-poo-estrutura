package controller;

import model.Pessoa;
import util.ArquivoUtil;
import estrutura.FilaAtendimento;
import estrutura.ListaUsuarios;

public class Sistema {

    public static ListaUsuarios listaUsuarios =
            new ListaUsuarios();

    public static FilaAtendimento fila =
            new FilaAtendimento();


    static {

        for (Pessoa p : ArquivoUtil.lerPessoas()) {

            fila.enfileirar(p);
        }
    }
}