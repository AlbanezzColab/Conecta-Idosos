package conectaidosos.modelo;

public class Idoso {

    private int id;
    private String nome;
    private int idade;
    private String telefone;
    private String cidade;
    private String preferenciaAtividades;
    private String observacoesSaude;

    public Idoso(int id, String nome, int idade, String telefone,
                 String cidade, String preferenciaAtividades, String observacoesSaude) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.telefone = telefone;
        this.cidade = cidade;
        this.preferenciaAtividades = preferenciaAtividades;
        this.observacoesSaude = observacoesSaude;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getCidade() {
        return cidade;
    }

    public String getPreferenciaAtividades() {
        return preferenciaAtividades;
    }

    public String getObservacoesSaude() {
        return observacoesSaude;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setPreferenciaAtividades(String preferenciaAtividades) {
        this.preferenciaAtividades = preferenciaAtividades;
    }

    public void setObservacoesSaude(String observacoesSaude) {
        this.observacoesSaude = observacoesSaude;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nNome: " + nome +
                "\nIdade: " + idade +
                "\nTelefone: " + telefone +
                "\nCidade: " + cidade +
                "\nPreferências de atividades: " + preferenciaAtividades +
                "\nObservações de saúde: " + observacoesSaude +
                "\n---------------------------";
    }
}