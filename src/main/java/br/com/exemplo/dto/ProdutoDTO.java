package br.com.exemplo.dto;

public class ProdutoDTO {
    private Long id;
    private String nome;
    private String precoFormatado;
    private boolean promocao;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPrecoFormatado() { return precoFormatado; }
    public void setPrecoFormatado(String precoFormatado) { this.precoFormatado = precoFormatado; }

    public boolean isPromocao() { return promocao; }
    public void setPromocao(boolean promocao) { this.promocao = promocao; }
}
