import java.util.ArrayList;
import java.util.List;

public class Kit {
    private String id;
    private List<Kit> kitsInside;
    private List<Product> productsInside;

    public Kit(String id) {
        this.id = id;
        this.kitsInside = new ArrayList<>();
        this.productsInside = new ArrayList<>();
    }

    public Kit(String id, List<Product> productsInside, List<Kit> kitsInside) {
        this.id = id;
        this.productsInside = productsInside != null ? new ArrayList<>(productsInside) : new ArrayList<>();
        this.kitsInside = kitsInside != null ? new ArrayList<>(kitsInside) : new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public List<Product> getComposicao() {
        List<Product> composicao = new ArrayList<>();
        for (Product p : productsInside) {
            composicao.add(p);
        }
        for (Kit k : kitsInside) {
            for (Product p : k.getComposicao()) {
                composicao.add(p);
            }
        }
        return composicao;
    }

    public double getPreco() {
        return precoGeral();
    }

    private double calculaPrecoKits() {
        double total = 0;
        for (Kit k : kitsInside) {
            total += k.getPreco();
        }
        return total;
    }

    private double calculaPrecoProdutos() {
        double total = 0;
        for (Product p : productsInside) {
            total += p.getPreco();
        }
        return total;
    }

    private double precoGeral() {
        return calculaPrecoProdutos() + calculaPrecoKits();
    }
}
