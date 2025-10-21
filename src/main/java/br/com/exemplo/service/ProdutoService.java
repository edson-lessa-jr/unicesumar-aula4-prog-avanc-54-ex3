package br.com.exemplo.service;

import br.com.exemplo.dao.ProdutoDAO;
import br.com.exemplo.dto.ProdutoDTO;
import br.com.exemplo.model.Produto;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProdutoService {
    private final ProdutoDAO dao = new ProdutoDAO();

    public void inicializar() {
        dao.criarTabelaSeNaoExistir();
    }

    public void salvar(String nome, String precoStr, boolean promocao) {
        java.math.BigDecimal preco = new java.math.BigDecimal(precoStr.replace(",", "."));
        br.com.exemplo.model.Produto p = new br.com.exemplo.model.Produto();
        p.setNome(nome);
        p.setPreco(preco);
        p.setPromocao(promocao);
        dao.inserir(p);
    }

    public List<ProdutoDTO> listarDTO() {
        List<Produto> entidades = dao.listarTodos();
        List<ProdutoDTO> dtos = new ArrayList<ProdutoDTO>();
        NumberFormat nf = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
        int i = 0;
        while (i < entidades.size()) {
            Produto e = entidades.get(i);
            ProdutoDTO d = new ProdutoDTO();
            d.setId(e.getId());
            d.setNome(e.getNome());
            d.setPrecoFormatado(nf.format(e.getPreco()));
            d.setPromocao(e.isPromocao());
            dtos.add(d);
            i = i + 1;
        }
        return dtos;
    }
}
