import java.util.List;

public class User {
    private String id;
    private String nome;
    private boolean isAdmin;

    public User(String id, String nome, boolean isAdmin) {
        this.id = id;
        this.nome = nome;
        this.isAdmin = isAdmin;
    }

    public String getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public boolean getIsAdmin() {
        return isAdmin;
    }

    public Kit getKit(String id, List<Kit> catalogoKits) {
        for (Kit k : catalogoKits) {
            if (k.getId().equals(id)) {
                return k;
            }
        }
        return null;
    }

    public Product getProduct(String id, List<Product> catalogoProducts) {
        for (Product p : catalogoProducts) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    public double getKitPrice(Kit kit) {
        return kit.getPreco();
    }

    public double getProductPrice(Product product) {
        return product.getPreco();
    }

    public boolean modifyKitProduct(Kit kit, List<Product> products, List<Kit> kits) {
        return kit.modificaComp(products, kits, this);
    }
}
