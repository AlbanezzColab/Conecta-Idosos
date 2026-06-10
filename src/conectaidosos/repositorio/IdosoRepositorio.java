package conectaidosos.repositorio;

import conectaidosos.modelo.Idoso;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class IdosoRepositorio {

    private ArrayList<Idoso> lista;
    private int proximoId;
    private String nomeArquivo = "idosos.csv";

    public IdosoRepositorio() {
        lista = new ArrayList<Idoso>();
        carregarDoArquivo();
        atualizarProximoId();
    }

    private void atualizarProximoId() {
        proximoId = 1;
        for (Idoso i : lista) {
            if (i.getId() >= proximoId) {
                proximoId = i.getId() + 1;
            }
        }
    }

    public Idoso criar(String nome, int idade, String telefone,
                       String cidade, String preferenciaAtividades, String observacoesSaude) {

        Idoso idoso = new Idoso(proximoId, nome, idade, telefone,
                cidade, preferenciaAtividades, observacoesSaude);
        lista.add(idoso);
        proximoId++;
        salvarNoArquivo();
        return idoso;
    }

    public ArrayList<Idoso> listarTodos() {
        return lista;
    }

    public Idoso buscarPorId(int id) {
        for (Idoso i : lista) {
            if (i.getId() == id) {
                return i;
            }
        }
        return null;
    }

    public boolean excluir(int id) {
        Idoso idoso = buscarPorId(id);
        if (idoso != null) {
            lista.remove(idoso);
            salvarNoArquivo();
            return true;
        }
        return false;
    }

    public void salvarNoArquivo() {
        Formatter saida = null;
        try {
            saida = new Formatter(nomeArquivo);

            for (Idoso i : lista) {
                saida.format("%d;%s;%d;%s;%s;%s;%s%n",
                        i.getId(),
                        i.getNome(),
                        i.getIdade(),
                        i.getTelefone(),
                        i.getCidade(),
                        i.getPreferenciaAtividades(),
                        i.getObservacoesSaude());
            }
        } catch (SecurityException e) {
            System.err.println("Permissão de escrita negada. Fechando...");
            System.exit(1);
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao abrir o arquivo de idosos para escrita.");
            System.exit(1);
        } catch (FormatterClosedException e) {
            System.err.println("Erro de escrita no arquivo de idosos.");
        } finally {
            if (saida != null) {
                saida.close();
            }
        }
    }

    private void carregarDoArquivo() {
        Scanner entrada = null;
        try {
            File arquivo = new File(nomeArquivo);
            if (!arquivo.exists()) {
                return;
            }

            entrada = new Scanner(arquivo, "UTF-8");

            while (entrada.hasNextLine()) {
                String linha = entrada.nextLine();
                if (linha.trim().equals("")) {
                    continue;
                }

                String[] partes = linha.split(";");
                if (partes.length < 7) {
                    continue;
                }

                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                int idade = Integer.parseInt(partes[2]);
                String telefone = partes[3];
                String cidade = partes[4];
                String preferencia = partes[5];
                String observacoes = partes[6];

                Idoso idoso = new Idoso(id, nome, idade, telefone,
                        cidade, preferencia, observacoes);
                lista.add(idoso);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo de idosos não encontrado.");
        } catch (NoSuchElementException e) {
            System.err.println("Arquivo de idosos corrompido.");
            if (entrada != null) entrada.close();
            System.exit(1);
        } catch (IllegalStateException e) {
            System.err.println("Erro na leitura do arquivo de idosos.");
            System.exit(1);
        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }
    }
}