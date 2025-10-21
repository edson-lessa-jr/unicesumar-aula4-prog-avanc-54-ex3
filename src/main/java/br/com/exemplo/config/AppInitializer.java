package br.com.exemplo.config;

import br.com.exemplo.dao.ProdutoDAO;
import br.com.exemplo.model.Produto;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.math.BigDecimal;

@WebListener
public class AppInitializer implements ServletContextListener {
    public void contextInitialized(ServletContextEvent sce) {
        ProdutoDAO dao = new ProdutoDAO();
        dao.criarTabelaSeNaoExistir();
        // inserir dados iniciais
        Produto p1 = new Produto();
        p1.setNome("Café");
        p1.setPreco(new BigDecimal("12.90"));
        p1.setPromocao(false);
        dao.inserir(p1);

        Produto p2 = new Produto();
        p2.setNome("Chocolate");
        p2.setPreco(new BigDecimal("7.50"));
        p2.setPromocao(true);
        dao.inserir(p2);
    }

    public void contextDestroyed(ServletContextEvent sce) {}
}
