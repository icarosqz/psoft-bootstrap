import java.util.ArrayList;
import java.util.List;

public class Alerta {
    private String userId;
    private List<Produto> produtos;
    private List<String> notificacoes;

    public Alerta(String userId, List<Produto> produtos) {
        this.userId = userId;
        this.produtos = new ArrayList<>(produtos);
        this.notificacoes = new ArrayList<>();
    }

    public Alerta(String userId) {
        this(userId, new ArrayList<>());
    }

    public String getUserId() {
        return userId;
    }

    public List<Produto> getProdutos() {
        return produtos;
    }

    public void addProduto(Produto produto) {
        if (!produtos.contains(produto)) {
            produtos.add(produto);
        }
    }

    public void notifica(Produto produto) {
        notificacoes.add("Produto disponivel: " + produto.getLink());
    }

    public void notifica(Produto produto, String cupom) {
        if (cupom != null && !cupom.isEmpty()) {
            notificacoes.add("Produto em promocao: " + produto.getLink() + " - Cupom: " + cupom);
        } else {
            notificacoes.add("Produto em promocao: " + produto.getLink());
        }
    }

    public List<String> getNotificacoes() {
        return notificacoes;
    }
}
