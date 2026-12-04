import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AgenteRecomendacao {
    private Map<String, List<Produto>> recomendadosPorCategoria;

    public AgenteRecomendacao() {
        this.recomendadosPorCategoria = new HashMap<>();
    }

    public void atualizaRecomendados(Produto produto) {
        if (produto == null) {
            return;
        }
        String categoria = produto.getCategoria();
        List<Produto> lista = recomendadosPorCategoria.get(categoria);
        if (lista == null) {
            lista = new ArrayList<>();
            recomendadosPorCategoria.put(categoria, lista);
        }
        if (!lista.contains(produto)) {
            lista.add(produto);
        }
    }

    public void atualizaRecomendados(List<Produto> produtos) {
        if (produtos == null) {
            return;
        }
        for (Produto produto : produtos) {
            atualizaRecomendados(produto);
        }
    }

    public List<Produto> getRecomendados(String categoria) {
        List<Produto> lista = recomendadosPorCategoria.get(categoria);
        if (lista == null) {
            return new ArrayList<>();
        }
        return lista;
    }

    public Map<String, List<Produto>> getRecomendadosPorCategoria() {
        return recomendadosPorCategoria;
    }
}
