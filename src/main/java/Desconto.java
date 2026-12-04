import java.util.ArrayList;
import java.util.List;

public class Desconto {
    private String id;
    private String cupom;
    private List<Produto> produtos;
    private float porcentagem;
    private float valorFixo;

    public Desconto(String id, List<Produto> produtos, float porcentagem, float valorFixo) {
        this.id = id;
        this.produtos = produtos != null ? new ArrayList<>(produtos) : new ArrayList<>();
        this.porcentagem = porcentagem;
        this.valorFixo = valorFixo;
        this.cupom = "";
    }

    public Desconto(String id, List<Produto> produtos) {
        this(id, produtos, 0, 0);
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public boolean verificaProduto(Produto produto) {
        return produtos.contains(produto);
    }

    public float getDesTotal() {
        float total = 0;
        for (Produto produto : produtos) {
            total += calculaDesTotal(porcentagem, valorFixo, produto);
        }
        return total;
    }

    public float getDesTotal(Produto produto) {
        if (!verificaProduto(produto)) {
            return 0;
        }
        return calculaDesTotal(porcentagem, valorFixo, produto);
    }

    private float calculaDesTotal(float porcentagem, float valorFixo, Produto produto) {
        if (produto == null) {
            return 0;
        }
        float desconto = produto.getPreco() * (porcentagem / 100.0f) + valorFixo;
        if (desconto > produto.getPreco()) {
            return produto.getPreco();
        }
        if (desconto < 0) {
            return 0;
        }
        return desconto;
    }

    public String getId() {
        return id;
    }

    public String getCupom() {
        return cupom;
    }

    public void setCupom(String cupom) {
        this.cupom = cupom;
    }

    public void addProduto(Produto produto) {
        if (produto != null && !produtos.contains(produto)) {
            produtos.add(produto);
        }
    }

    public boolean removeProduto(Produto produto) {
        return produtos.remove(produto);
    }

    public void setPorcentagem(float porcentagem) {
        this.porcentagem = porcentagem;
    }

    public void setValorFixo(float valorFixo) {
        this.valorFixo = valorFixo;
    }

    public void chamaAlerta(List<Alerta> alertas) {
        if (alertas == null) {
            return;
        }
        for (Alerta alerta : alertas) {
            for (Produto produto : produtos) {
                if (alerta.getProdutos().contains(produto)) {
                    alerta.notifica(produto, cupom);
                }
            }
        }
    }
}
