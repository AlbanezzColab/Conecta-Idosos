package conectaidosos.modelo;

public class Atividade {

    private int id;
    private String titulo;
    private String categoria;
    private String descricao;
    private String endereco;
    private String contato;
    private String tipoAcesso;
    private String publicoAlvo;

    public Atividade(int id, String titulo, String categoria, String descricao,
                     String endereco, String contato, String tipoAcesso, String publicoAlvo) {
        this.id = id;
        this.titulo = titulo;
        this.categoria = categoria;
        this.descricao = descricao;
        this.endereco = endereco;
        this.contato = contato;
        this.tipoAcesso = tipoAcesso;
        this.publicoAlvo = publicoAlvo;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getContato() {
        return contato;
    }

    public String getTipoAcesso() {
        return tipoAcesso;
    }

    public String getPublicoAlvo() {
        return publicoAlvo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public void setContato(String contato) {
        this.contato = contato;
    }

    public void setTipoAcesso(String tipoAcesso) {
        this.tipoAcesso = tipoAcesso;
    }

    public void setPublicoAlvo(String publicoAlvo) {
        this.publicoAlvo = publicoAlvo;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                "\nTítulo: " + titulo +
                "\nCategoria: " + categoria +
                "\nDescrição: " + descricao +
                "\nEndereço: " + endereco +
                "\nContato: " + contato +
                "\nTipo de acesso: " + tipoAcesso +
                "\nPúblico-alvo: " + publicoAlvo +
                "\n---------------------------";
    }
}