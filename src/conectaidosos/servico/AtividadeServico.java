package conectaidosos.servico;

import conectaidosos.modelo.Atividade;
import conectaidosos.repositorio.AtividadeRepositorio;

import java.util.ArrayList;

public class AtividadeServico {

    private AtividadeRepositorio repositorio;

    public AtividadeServico(AtividadeRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Atividade criarAtividade(String titulo, String categoria, String descricao,
                                    String endereco, String contato, String tipoAcesso, String publicoAlvo) {

        if (titulo == null || titulo.trim().equals("")) {
            System.out.println("Título não pode ser vazio.");
            return null;
        }

        if (categoria == null || categoria.trim().equals("")) {
            System.out.println("Categoria não pode ser vazia.");
            return null;
        }

        return repositorio.criar(titulo, categoria, descricao, endereco,
                contato, tipoAcesso, publicoAlvo);
    }

    public ArrayList<Atividade> listarAtividades() {
        return repositorio.listarTodas();
    }

    public Atividade buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    public boolean atualizarAtividade(int id, String titulo, String categoria, String descricao,
                                      String endereco, String contato, String tipoAcesso, String publicoAlvo) {
        Atividade atividade = repositorio.buscarPorId(id);
        if (atividade == null) {
            System.out.println("Atividade não encontrada.");
            return false;
        }

        if (titulo != null && !titulo.trim().equals("")) {
            atividade.setTitulo(titulo);
        }
        if (categoria != null && !categoria.trim().equals("")) {
            atividade.setCategoria(categoria);
        }
        if (descricao != null && !descricao.trim().equals("")) {
            atividade.setDescricao(descricao);
        }
        if (endereco != null && !endereco.trim().equals("")) {
            atividade.setEndereco(endereco);
        }
        if (contato != null && !contato.trim().equals("")) {
            atividade.setContato(contato);
        }
        if (tipoAcesso != null && !tipoAcesso.trim().equals("")) {
            atividade.setTipoAcesso(tipoAcesso);
        }
        if (publicoAlvo != null && !publicoAlvo.trim().equals("")) {
            atividade.setPublicoAlvo(publicoAlvo);
        }

        repositorio.salvarNoArquivo();
        return true;
    }

    public boolean excluirAtividade(int id) {
        return repositorio.excluir(id);
    }
}