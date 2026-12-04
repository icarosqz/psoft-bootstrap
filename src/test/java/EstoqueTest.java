import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class EstoqueTest {
    private Estoque estoque;
    private Produto notebook;
    private Produto fone;
    private Produto livro;

    @BeforeEach
    void setUp() {
        estoque = new Estoque("Nordeste");
        notebook = new Produto("p1", 3000.0f, "https://loja.com/p1", "eletronicos");
        fone = new Produto("p2", 200.0f, "https://loja.com/p2", "eletronicos");
        livro = new Produto("p3", 80.0f, "https://loja.com/p3", "livros");
    }

    @Test
    void deveNotificarUsuarioQuandoProdutoFicaDisponivel() {
        Alerta alertaAna = new Alerta("ana", Collections.singletonList(notebook));
        Alerta alertaJoao = new Alerta("joao", Collections.singletonList(livro));
        estoque.addAlerta(alertaAna);
        estoque.addAlerta(alertaJoao);

        estoque.setProduto(notebook);

        assertEquals(1, alertaAna.getNotificacoes().size());
        assertTrue(alertaAna.getNotificacoes().get(0).contains(notebook.getLink()));
        assertTrue(alertaJoao.getNotificacoes().isEmpty());
    }

    @Test
    void naoDeveReenviarNotificacaoDeProdutoAnteriorAoAdicionarOutro() {
        Alerta alertaAna = new Alerta("ana", Collections.singletonList(notebook));
        estoque.addAlerta(alertaAna);

        estoque.setProduto(notebook);
        estoque.setProduto(fone);

        assertEquals(1, alertaAna.getNotificacoes().size());
    }

    @Test
    void deveAcionarAgenteLogisticaAoDisponibilizarProduto() {
        estoque.setProduto(notebook);

        AgenteLogistica aglog = estoque.getAgenteLogistica();
        assertTrue(aglog.temEntregaCalculada(notebook));

        Map<String, Integer> prazos = aglog.getEntregas(notebook);
        assertEquals(2, prazos.get("Nordeste"));
        assertEquals(5, prazos.get("Sudeste"));
        assertFalse(estoque.chamaAglog(null));
    }

    @Test
    void deveNotificarUsuarioComLinkECupomQuandoEntraEmPromocao() {
        Alerta alertaAna = new Alerta("ana", Collections.singletonList(notebook));
        Alerta alertaJoao = new Alerta("joao", Collections.singletonList(livro));
        estoque.addAlerta(alertaAna);
        estoque.addAlerta(alertaJoao);

        estoque.criaDesc(10.0f, 100.0f, Collections.singletonList(notebook), "NOTE10");

        assertEquals(1, alertaAna.getNotificacoes().size());
        String notificacao = alertaAna.getNotificacoes().get(0);
        assertTrue(notificacao.contains(notebook.getLink()));
        assertTrue(notificacao.contains("NOTE10"));
        assertTrue(alertaJoao.getNotificacoes().isEmpty());
    }

    @Test
    void deveAtualizarAgenteRecomendacaoPorCategoriaNaPromocao() {
        List<Produto> produtosPromocao = Arrays.asList(notebook, livro);
        estoque.criaDesc(15.0f, 0.0f, produtosPromocao, "PROMO15");

        AgenteRecomendacao recomendacao = estoque.getAgenteRecomendacao();
        assertEquals(Collections.singletonList(notebook), recomendacao.getRecomendados("eletronicos"));
        assertEquals(Collections.singletonList(livro), recomendacao.getRecomendados("livros"));
        assertFalse(recomendacao.getRecomendados("eletronicos").contains(fone));
    }

    @Test
    void deveCalcularDescontoTotalEAtualizarProdutosDoDesconto() {
        Desconto desconto = new Desconto("D1", Collections.singletonList(fone), 10.0f, 30.0f);
        desconto.setCupom("FONE50");

        assertEquals("D1", desconto.getId());
        assertEquals("FONE50", desconto.getCupom());
        assertTrue(desconto.verificaProduto(fone));
        assertFalse(desconto.verificaProduto(livro));
        assertEquals(50.0f, desconto.getDesTotal(fone), 0.01f);
        assertEquals(50.0f, desconto.getDesTotal(), 0.01f);

        desconto.addProduto(livro);
        assertTrue(desconto.verificaProduto(livro));
        assertEquals(88.0f, desconto.getDesTotal(), 0.01f);

        desconto.setPorcentagem(20.0f);
        desconto.setValorFixo(10.0f);
        assertEquals(50.0f, desconto.getDesTotal(fone), 0.01f);

        assertTrue(desconto.removeProduto(livro));
        assertFalse(desconto.verificaProduto(livro));
    }

    @Test
    void deveUsarValoresPadraoNoConstrutorOriginalDeProduto() {
        Produto simples = new Produto("p99", 50.0f);

        assertEquals("p99", simples.getId());
        assertEquals(50.0f, simples.getPreco(), 0.01f);
        assertNotNull(simples.getLink());
        assertEquals("geral", simples.getCategoria());

        simples.setPreco(45.0f);
        assertEquals(45.0f, simples.getPreco(), 0.01f);
    }
}
