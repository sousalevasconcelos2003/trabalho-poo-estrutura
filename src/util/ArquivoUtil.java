package util;

import model.Pessoa;
import java.io.*;
import java.util.ArrayList;

public class ArquivoUtil {

    private static final String ARQUIVO_FILA =
            "fila.txt";

    public static void salvarPessoa(Pessoa pessoa) {

        try {

            FileWriter fw =
                    new FileWriter(ARQUIVO_FILA, true);

            PrintWriter pw =
                    new PrintWriter(fw);

            pw.println(
                    pessoa.getId() + ";" +
                            pessoa.getNome() + ";" +
                            pessoa.getTelefone() + ";" +
                            pessoa.getEmail()
            );

            pw.close();

        } catch (IOException e) {

            System.out.println(
                    "Erro ao salvar arquivo."
            );
        }
    }

    public static ArrayList<Pessoa> lerPessoas() {

        ArrayList<Pessoa> lista =
                new ArrayList<>();

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ARQUIVO_FILA)
                    );

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados =
                        linha.split(";");

                int id =
                        Integer.parseInt(dados[0]);

                String nome = dados[1];

                String telefone = dados[2];

                String email = dados[3];

                Pessoa pessoa =
                        new Pessoa(
                                id,
                                nome,
                                telefone,
                                email
                        );

                lista.add(pessoa);
            }

            br.close();

        } catch (IOException e) {

            System.out.println(
                    "Arquivo ainda não existe."
            );
        }

        return lista;
    }

    public static void reescreverFila(String conteudo) {

        try {

            PrintWriter pw =
                    new PrintWriter(ARQUIVO_FILA);

            pw.print(conteudo);

            pw.close();

        } catch (IOException e) {

            System.out.println(
                    "Erro ao atualizar arquivo."
            );
        }
    }
}

