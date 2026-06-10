package conectaidosos.servico;

import conectaidosos.modelo.Idoso;
import conectaidosos.repositorio.IdosoRepositorio;

import java.util.ArrayList;

public class IdosoServico {

    private IdosoRepositorio repositorio;

    public IdosoServico(IdosoRepositorio repositorio) {
        this.repositorio = repositorio;
    }

    public Idoso criarIdoso(String nome, int idade, String telefone,
                            String cidade, String preferenciaAtividades, String observacoesSaude) {

        if (nome == null || nome.trim().equals("")) {
            System.out.println("Nome não pode ser vazio.");
            return null;
        }

        if (idade <= 0) {
            System.out.println("Idade inválida.");
            return null;
        }

        return repositorio.criar(nome, idade, telefone, cidade, preferenciaAtividades, observacoesSaude);
    }

    public ArrayList<Idoso> listarIdosos() {
        return repositorio.listarTodos();
    }

    public Idoso buscarPorId(int id) {
        return repositorio.buscarPorId(id);
    }

    public boolean atualizarIdoso(int id, String nome, Integer idade, String telefone,
                                  String cidade, String preferenciaAtividades, String observacoesSaude) {
        Idoso idoso = repositorio.buscarPorId(id);
        if (idoso == null) {
            System.out.println("Idoso não encontrado.");
            return false;
        }

        if (nome != null && !nome.trim().equals("")) {
            idoso.setNome(nome);
        }
        if (idade != null && idade > 0) {
            idoso.setIdade(idade);
        }
        if (telefone != null && !telefone.trim().equals("")) {
            idoso.setTelefone(telefone);
        }
        if (cidade != null && !cidade.trim().equals("")) {
            idoso.setCidade(cidade);
        }
        if (preferenciaAtividades != null && !preferenciaAtividades.trim().equals("")) {
            idoso.setPreferenciaAtividades(preferenciaAtividades);
        }
        if (observacoesSaude != null && !observacoesSaude.trim().equals("")) {
            idoso.setObservacoesSaude(observacoesSaude);
        }

        repositorio.salvarNoArquivo();
        return true;
    }

    public boolean excluirIdoso(int id) {
        return repositorio.excluir(id);
    }
}