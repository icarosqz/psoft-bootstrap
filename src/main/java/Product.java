public class Product {
    private String id;
    private TipoProduct tipo;
    private String nome;
    private String desc;
    private double preco;
    private int estoque;

    public Product(String id, TipoProduct tipo, String nome, String desc, double preco, int estoque) {
        this.id = id;
        this.tipo = tipo;
        this.nome = nome;
        this.desc = desc;
        this.preco = preco;
        this.estoque = estoque;
    }

    public String getId() {
        return id;
    }

    public double getPreco() {
        return preco;
    }

    public TipoProduct getTipo() {
        return tipo;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }

    public String getDesc() {
        return desc;
    }
}
