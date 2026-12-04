import java.util.ArrayList;
import java.util.List;

public class Estoque {
    private String local;
    private List<Produto> produtos;
    private List<Desconto> descontos;
    private List<Alerta> alertas;
    private AgenteLogistica agenteLogistica;
    private AgenteRecomendacao agenteRecomendacao;
    private Produto ultimoProduto;

    public Estoque(String local) {
        this(local, new AgenteLogistica(), new AgenteRecomendacao());
    }

    public Estoque(String local, AgenteLogistica agenteLogistica, AgenteRecomendacao agenteRecomendacao) {
        this.local = local;
        this.produtos = new ArrayList<>();
        this.descontos = new ArrayList<>();
        this.alertas = new ArrayList<>();
        this.agenteLogistica = agenteLogistica;
        this.agenteRecomendacao = agenteRecomendacao;
    }

    public void setProduto(Produto produto) {
        if (produto == null) {
            return;
        }
        if (!produtos.contains(produto)) {
            produtos.add(produto);
        }
        chamaAglog(produto);
        this.ultimoProduto = produto;
        chamaAlerta();
        this.ultimoProduto = null;
    }

    public String getLocal() {
        return local;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void setDesconto(Desconto desconto) {
        if (desconto != null) {
            descontos.add(desconto);
        }
    }

    public List<Desconto> getDescontos() {
        return descontos;
    }

    public Desconto criaDesc(float porcentagem, float valorFixo, List<Produto> produtos, String cupom) {
        String id = "DESC-" + (descontos.size() + 1);
        Desconto desconto = new Desconto(id, produtos, porcentagem, valorFixo);
        if (cupom != null) {
            desconto.setCupom(cupom);
        }
        setDesconto(desconto);
        desconto.chamaAlerta(alertas);
        if (agenteRecomendacao != null) {
            agenteRecomendacao.atualizaRecomendados(desconto.getProdutos());
        }
        return desconto;
    }

    public void chamaAlerta() {
        if (ultimoProduto != null) {
            for (Alerta alerta : alertas) {
                if (alerta.getProdutos().contains(ultimoProduto)) {
                    alerta.notifica(ultimoProduto);
                }
            }
            return;
        }
        for (Alerta alerta : alertas) {
            for (Produto produto : produtos) {
                if (alerta.getProdutos().contains(produto)) {
                    alerta.notifica(produto);
                }
            }
        }
    }

    public boolean chamaAglog(Produto produto) {
        if (agenteLogistica == null || produto == null) {
            return false;
        }
        return agenteLogistica.calculaEntrega(produto, local);
    }

    public void addAlerta(Alerta alerta) {
        if (alerta != null && !alertas.contains(alerta)) {
            alertas.add(alerta);
        }
    }

    public AgenteLogistica getAgenteLogistica() {
        return agenteLogistica;
    }

    public AgenteRecomendacao getAgenteRecomendacao() {
        return agenteRecomendacao;
    }
}
