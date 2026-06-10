package conectaidosos.menu;

import conectaidosos.modelo.Atividade;
import conectaidosos.modelo.Idoso;
import conectaidosos.repositorio.AtividadeRepositorio;
import conectaidosos.repositorio.IdosoRepositorio;
import conectaidosos.servico.AtividadeServico;
import conectaidosos.servico.IdosoServico;

import java.util.ArrayList;
import java.util.Scanner;

public class MenuPrincipal {

    private Scanner scanner;
    private AtividadeServico atividadeServico;
    private IdosoServico idosoServico;

    public MenuPrincipal() {
        scanner = new Scanner(System.in);
        AtividadeRepositorio atividadeRepositorio = new AtividadeRepositorio();
        IdosoRepositorio idosoRepositorio = new IdosoRepositorio();
        atividadeServico = new AtividadeServico(atividadeRepositorio);
        idosoServico = new IdosoServico(idosoRepositorio);
    }

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("===== Conecta Idosos =====");
            System.out.println("1 - Cadastrar atividade/serviço");
            System.out.println("2 - Listar atividades/serviços");
            System.out.println("3 - Buscar atividade por ID");
            System.out.println("4 - Atualizar atividade");
            System.out.println("5 - Excluir atividade");
            System.out.println("------------------------------------");
            System.out.println("6 - Cadastrar novo usuário");
            System.out.println("7 - Listar usuários");
            System.out.println("8 - Buscar usuários por ID");
            System.out.println("9 - Atualizar usuários");
            System.out.println("10 - Excluir usuário");
            System.out.println("------------------------------------");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = lerInteiro();

            switch (opcao) {
                case 1:
                    cadastrarAtividade();
                    break;
                case 2:
                    listarAtividades();
                    break;
                case 3:
                    buscarAtividadePorId();
                    break;
                case 4:
                    atualizarAtividade();
                    break;
                case 5:
                    excluirAtividade();
                    break;
                case 6:
                    cadastrarIdoso();
                    break;
                case 7:
                    listarIdosos();
                    break;
                case 8:
                    buscarIdosoPorId();
                    break;
                case 9:
                    atualizarIdoso();
                    break;
                case 10:
                    excluirIdoso();
                    break;
                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }

    private int lerInteiro() {
        int valor = -1;
        try {
            valor = Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            System.out.println("Valor inválido, usando -1.");
        }
        return valor;
    }

    // ========= MÉTODOS DE ATIVIDADES =========

    private void cadastrarAtividade() {
        System.out.println("--- Novo cadastro de atividade ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Categoria (associação, centro de beleza, evento, entretenimento, biblioteca): ");
        String categoria = scanner.nextLine();

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine();

        System.out.print("Endereço: ");
        String endereco = scanner.nextLine();

        System.out.print("Contato (telefone/e-mail): ");
        String contato = scanner.nextLine();

        System.out.print("Tipo de acesso (presencial/online): ");
        String tipoAcesso = scanner.nextLine();

        System.out.print("Público-alvo: ");
        String publicoAlvo = scanner.nextLine();

        Atividade atividade = atividadeServico.criarAtividade(titulo, categoria, descricao,
                endereco, contato, tipoAcesso, publicoAlvo);

        if (atividade != null) {
            System.out.println("Atividade cadastrada com sucesso! ID: " + atividade.getId());
        } else {
            System.out.println("Falha ao cadastrar atividade.");
        }
    }

    private void listarAtividades() {
        System.out.println("--- Lista de atividades/serviços ---");
        ArrayList<Atividade> atividades = atividadeServico.listarAtividades();
        if (atividades.isEmpty()) {
            System.out.println("Nenhuma atividade cadastrada.");
        } else {
            for (Atividade a : atividades) {
                System.out.println(a.toString());
            }
        }
    }

    private void buscarAtividadePorId() {
        System.out.print("Digite o ID da atividade: ");
        int id = lerInteiro();
        Atividade atividade = atividadeServico.buscarPorId(id);
        if (atividade == null) {
            System.out.println("Atividade não encontrada.");
        } else {
            System.out.println(atividade.toString());
        }
    }

    private void atualizarAtividade() {
        System.out.print("Digite o ID da atividade a atualizar: ");
        int id = lerInteiro();
        Atividade atividade = atividadeServico.buscarPorId(id);

        if (atividade == null) {
            System.out.println("Atividade não encontrada.");
            return;
        }

        System.out.println("Deixe em branco o que não quiser alterar.");

        System.out.println("Título atual: " + atividade.getTitulo());
        System.out.print("Novo título: ");
        String titulo = scanner.nextLine();

        System.out.println("Categoria atual: " + atividade.getCategoria());
        System.out.print("Nova categoria: ");
        String categoria = scanner.nextLine();

        System.out.println("Descrição atual: " + atividade.getDescricao());
        System.out.print("Nova descrição: ");
        String descricao = scanner.nextLine();

        System.out.println("Endereço atual: " + atividade.getEndereco());
        System.out.print("Novo endereço: ");
        String endereco = scanner.nextLine();

        System.out.println("Contato atual: " + atividade.getContato());
        System.out.print("Novo contato: ");
        String contato = scanner.nextLine();

        System.out.println("Tipo de acesso atual: " + atividade.getTipoAcesso());
        System.out.print("Novo tipo de acesso: ");
        String tipoAcesso = scanner.nextLine();

        System.out.println("Público-alvo atual: " + atividade.getPublicoAlvo());
        System.out.print("Novo público-alvo: ");
        String publicoAlvo = scanner.nextLine();

        boolean ok = atividadeServico.atualizarAtividade(id, titulo, categoria, descricao,
                endereco, contato, tipoAcesso, publicoAlvo);

        if (ok) {
            System.out.println("Atividade atualizada com sucesso!");
        } else {
            System.out.println("Falha ao atualizar atividade.");
        }
    }

    private void excluirAtividade() {
        System.out.print("Digite o ID da atividade a excluir: ");
        int id = lerInteiro();
        boolean ok = atividadeServico.excluirAtividade(id);
        if (ok) {
            System.out.println("Atividade excluída com sucesso!");
        } else {
            System.out.println("Atividade não encontrada.");
        }
    }

    // ========= MÉTODOS DE IDOSOS =========

    private void cadastrarIdoso() {
        System.out.println("--- Novo cadastro de idoso ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Idade: ");
        int idade = lerInteiro();

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine();

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine();

        System.out.print("Preferências de atividades (ex.: caminhada, leitura, dança): ");
        String preferencias = scanner.nextLine();

        System.out.print("Observações de saúde (ex.: mobilidade reduzida, usa bengala): ");
        String observacoes = scanner.nextLine();

        Idoso idoso = idosoServico.criarIdoso(nome, idade, telefone, cidade, preferencias, observacoes);

        if (idoso != null) {
            System.out.println("Idoso cadastrado com sucesso! ID: " + idoso.getId());
        } else {
            System.out.println("Falha ao cadastrar idoso.");
        }
    }

    private void listarIdosos() {
        System.out.println("--- Lista de idosos cadastrados ---");
        ArrayList<Idoso> idosos = idosoServico.listarIdosos();
        if (idosos.isEmpty()) {
            System.out.println("Nenhum idoso cadastrado.");
        } else {
            for (Idoso i : idosos) {
                System.out.println(i.toString());
            }
        }
    }

    private void buscarIdosoPorId() {
        System.out.print("Digite o ID do idoso: ");
        int id = lerInteiro();
        Idoso idoso = idosoServico.buscarPorId(id);
        if (idoso == null) {
            System.out.println("Idoso não encontrado.");
        } else {
            System.out.println(idoso.toString());
        }
    }

    private void atualizarIdoso() {
        System.out.print("Digite o ID do idoso a atualizar: ");
        int id = lerInteiro();
        Idoso idoso = idosoServico.buscarPorId(id);

        if (idoso == null) {
            System.out.println("Idoso não encontrado.");
            return;
        }

        System.out.println("Deixe em branco o que não quiser alterar.");

        System.out.println("Nome atual: " + idoso.getNome());
        System.out.print("Novo nome: ");
        String nome = scanner.nextLine();

        System.out.println("Idade atual: " + idoso.getIdade());
        System.out.print("Nova idade (ou deixe em branco): ");
        String idadeTexto = scanner.nextLine();
        Integer idade = null;
        if (!idadeTexto.trim().equals("")) {
            try {
                idade = Integer.parseInt(idadeTexto);
            } catch (NumberFormatException e) {
                System.out.println("Idade inválida. Não será alterada.");
            }
        }

        System.out.println("Telefone atual: " + idoso.getTelefone());
        System.out.print("Novo telefone: ");
        String telefone = scanner.nextLine();

        System.out.println("Cidade atual: " + idoso.getCidade());
        System.out.print("Nova cidade: ");
        String cidade = scanner.nextLine();

        System.out.println("Preferências atuais: " + idoso.getPreferenciaAtividades());
        System.out.print("Novas preferências: ");
        String preferencias = scanner.nextLine();

        System.out.println("Observações atuais: " + idoso.getObservacoesSaude());
        System.out.print("Novas observações de saúde: ");
        String observacoes = scanner.nextLine();

        boolean ok = idosoServico.atualizarIdoso(id, nome, idade, telefone,
                cidade, preferencias, observacoes);

        if (ok) {
            System.out.println("Idoso atualizado com sucesso!");
        } else {
            System.out.println("Falha ao atualizar idoso.");
        }
    }

    private void excluirIdoso() {
        System.out.print("Digite o ID do idoso a excluir: ");
        int id = lerInteiro();
        boolean ok = idosoServico.excluirIdoso(id);
        if (ok) {
            System.out.println("Idoso excluído com sucesso!");
        } else {
            System.out.println("Idoso não encontrado.");
        }
    }
}