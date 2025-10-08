public class Pokemon {
    private String nome;
    private String descricao;
    private String tipo;
    private String caminhoImagem; // agora é um caminho no classpath

    public Pokemon(String nome, String descricao, String tipo, String caminhoImagem) {
        this.nome = nome;
        this.descricao = descricao;
        this.tipo = tipo;
        this.caminhoImagem = caminhoImagem;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }
    
    public String getTipo(){
        return tipo;
    }

    public String getCaminhoImagem() {
        return caminhoImagem;
    }
}