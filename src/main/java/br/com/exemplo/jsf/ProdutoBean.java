package br.com.exemplo.jsf;

import br.com.exemplo.dto.ProdutoDTO;
import br.com.exemplo.service.ProdutoService;

import javax.annotation.PostConstruct;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import java.io.Serializable;
import java.util.List;

@ManagedBean(name = "produtoBean")
@ViewScoped
public class ProdutoBean implements Serializable {
    private String nome;
    private String preco; // manter como String para entrada simples
    private boolean promocao;

    private List<ProdutoDTO> lista;

    private ProdutoService service = new ProdutoService();

    @PostConstruct
    public void init() {
        service.inicializar();
        carregar();
    }

    public void salvar() {
        service.salvar(nome, preco, promocao);
        nome = null;
        preco = null;
        promocao = false;
        carregar();
    }

    public void carregar() {
        lista = service.listarDTO();
    }

    // getters e setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getPreco() { return preco; }
    public void setPreco(String preco) { this.preco = preco; }

    public boolean isPromocao() { return promocao; }
    public void setPromocao(boolean promocao) { this.promocao = promocao; }

    public List<ProdutoDTO> getLista() { return lista; }
    public void setLista(List<ProdutoDTO> lista) { this.lista = lista; }
}
