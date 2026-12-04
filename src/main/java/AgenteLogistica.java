import java.util.HashMap;
import java.util.Map;

public class AgenteLogistica {
    private static final String[] REGIOES = {"Norte", "Nordeste", "Centro-Oeste", "Sudeste", "Sul"};
    private Map<String, Map<String, Integer>> entregasPorProduto;

    public AgenteLogistica() {
        this.entregasPorProduto = new HashMap<>();
    }

    public boolean calculaEntrega(Produto produto, String localEstoque) {
        if (produto == null || localEstoque == null) {
            return false;
        }
        Map<String, Integer> prazos = new HashMap<>();
        for (String regiao : REGIOES) {
            if (regiao.equalsIgnoreCase(localEstoque)) {
                prazos.put(regiao, 2);
            } else {
                prazos.put(regiao, 5);
            }
        }
        entregasPorProduto.put(produto.getId(), prazos);
        return true;
    }

    public Map<String, Integer> getEntregas(Produto produto) {
        if (produto == null) {
            return null;
        }
        return entregasPorProduto.get(produto.getId());
    }

    public boolean temEntregaCalculada(Produto produto) {
        return produto != null && entregasPorProduto.containsKey(produto.getId());
    }
}
