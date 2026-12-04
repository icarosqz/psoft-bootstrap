public class Produto {
    private String id;
    private float preco;
    private String link;
    private String categoria;

    public Produto(String id, float preco) {
        this(id, preco, "https://loja.com/produto/" + id, "geral");
    }

    public Produto(String id, float preco, String link, String categoria) {
        this.id = id;
        this.preco = preco;
        this.link = link;
        this.categoria = categoria;
    }

    public String getId() {
        return id;
    }

    public float getPreco() {
        return preco;
    }

    public void setPreco(float preco) {
        this.preco = preco;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Produto outro = (Produto) obj;
        return id != null && id.equals(outro.id);
    }

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }
}
