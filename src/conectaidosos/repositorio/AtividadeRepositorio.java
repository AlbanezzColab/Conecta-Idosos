package conectaidosos.repositorio;

import conectaidosos.modelo.Atividade;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.FormatterClosedException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class AtividadeRepositorio {

    private ArrayList<Atividade> lista;
    private int proximoId;
    private String nomeArquivo = "atividades.csv";

    public AtividadeRepositorio() {
        lista = new ArrayList<Atividade>();
        carregarDoArquivo();
        atualizarProximoId();
    }

    private void atualizarProximoId() {
        proximoId = 1;
        for (Atividade a : lista) {
            if (a.getId() >= proximoId) {
                proximoId = a.getId() + 1;
            }
        }
    }

    public Atividade criar(String titulo, String categoria, String descricao,
                           String endereco, String contato, String tipoAcesso, String publicoAlvo) {

        Atividade atividade = new Atividade(proximoId, titulo, categoria, descricao,
                endereco, contato, tipoAcesso, publicoAlvo);
        lista.add(atividade);
        proximoId++;
        salvarNoArquivo();
        return atividade;
    }

    public ArrayList<Atividade> listarTodas() {
        return lista;
    }

    public Atividade buscarPorId(int id) {
        for (Atividade a : lista) {
            if (a.getId() == id) {
                return a;
            }
        }
        return null;
    }

    public boolean excluir(int id) {
        Atividade atividade = buscarPorId(id);
        if (atividade != null) {
            lista.remove(atividade);
            salvarNoArquivo();
            return true;
        }
        return false;
    }

    public void salvarNoArquivo() {
        Formatter saida = null;
        try {
            saida = new Formatter(nomeArquivo);

            for (Atividade a : lista) {
                saida.format("%d;%s;%s;%s;%s;%s;%s;%s%n",
                        a.getId(),
                        a.getTitulo(),
                        a.getCategoria(),
                        a.getDescricao(),
                        a.getEndereco(),
                        a.getContato(),
                        a.getTipoAcesso(),
                        a.getPublicoAlvo());
            }
        } catch (SecurityException e) {
            System.err.println("Permissão de escrita negada. Fechando...");
            System.exit(1);
        } catch (FileNotFoundException e) {
            System.err.println("Erro ao abrir o arquivo para escrita.");
            System.exit(1);
        } catch (FormatterClosedException e) {
            System.err.println("Erro de escrita no arquivo.");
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
                if (partes.length < 8) {
                    continue;
                }

                int id = Integer.parseInt(partes[0]);
                String titulo = partes[1];
                String categoria = partes[2];
                String descricao = partes[3];
                String endereco = partes[4];
                String contato = partes[5];
                String tipoAcesso = partes[6];
                String publicoAlvo = partes[7];

                Atividade atividade = new Atividade(id, titulo, categoria, descricao,
                        endereco, contato, tipoAcesso, publicoAlvo);
                lista.add(atividade);
            }

        } catch (FileNotFoundException e) {
            System.err.println("Arquivo de atividades não encontrado.");
        } catch (NoSuchElementException e) {
            System.err.println("Arquivo corrompido.");
            if (entrada != null) entrada.close();
            System.exit(1);
        } catch (IllegalStateException e) {
            System.err.println("Erro na leitura do arquivo.");
            System.exit(1);
        } finally {
            if (entrada != null) {
                entrada.close();
            }
        }
    }
}