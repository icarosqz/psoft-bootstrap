import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        TipoProduct periferico = new TipoProduct("T1", "Periferico");
        TipoProduct audio = new TipoProduct("T2", "Audio");
        TipoProduct acessorio = new TipoProduct("T3", "Acessorio");

        Product mouse = new Product("P1", periferico, "Mouse Gamer", "Mouse optico 6400 DPI", 150.0, 20);
        Product teclado = new Product("P2", periferico, "Teclado Mecanico", "Teclado switch azul", 300.0, 15);
        Product headset = new Product("P3", audio, "Headset USB", "Headset com microfone", 250.0, 10);
        Product mousepad = new Product("P4", acessorio, "Mousepad Grande", "Mousepad 80x30cm", 80.0, 30);

        List<Product> catalogoProducts = new ArrayList<>();
        catalogoProducts.add(mouse);
        catalogoProducts.add(teclado);
        catalogoProducts.add(headset);
        catalogoProducts.add(mousepad);

        User admin = new User("U1", "Carlos", true);
        User cliente = new User("U2", "Ana", false);

        Kit kitBasico = new Kit("K1");
        kitBasico.adicionarProduct(mouse, admin);
        kitBasico.adicionarProduct(teclado, admin);

        Kit kitCompleto = new Kit("K2");
        kitCompleto.adicionarProduct(headset, admin);
        kitCompleto.adicionarKit(kitBasico, admin);

        List<Kit> catalogoKits = new ArrayList<>();
        catalogoKits.add(kitBasico);
        catalogoKits.add(kitCompleto);

        Product prodBuscado = cliente.getProduct("P1", catalogoProducts);
        System.out.println("Produto buscado: " + prodBuscado.getNome() + " - " + prodBuscado.getDesc());
        System.out.println("Tipo: " + prodBuscado.getTipo().getNome() + " | Estoque: " + prodBuscado.getEstoque());
        System.out.println("Preco do produto: R$ " + cliente.getProductPrice(prodBuscado));

        System.out.println();

        Kit kitBuscado = cliente.getKit("K2", catalogoKits);
        System.out.println("Kit buscado: " + kitBuscado.getId());
        System.out.println("Preco total do kit completo: R$ " + cliente.getKitPrice(kitBuscado));
        System.out.println("Composicao do kit completo:");
        for (Product p : kitBuscado.getComposicao()) {
            System.out.println("- " + p.getNome() + " (R$ " + p.getPreco() + ")");
        }

        System.out.println();

        boolean clienteAdicionou = kitBasico.adicionarProduct(mousepad, cliente);
        System.out.println("Cliente comum conseguiu adicionar produto no kit: " + clienteAdicionou);

        boolean adminAdicionou = kitBasico.adicionarProduct(mousepad, admin);
        System.out.println("Admin conseguiu adicionar produto no kit: " + adminAdicionou);
        System.out.println("Novo preco do kit basico: R$ " + admin.getKitPrice(kitBasico));
        System.out.println("Novo preco do kit completo: R$ " + admin.getKitPrice(kitCompleto));

        boolean adminRemoveu = kitBasico.removerProduct(mousepad, admin);
        System.out.println("Admin conseguiu remover produto do kit: " + adminRemoveu);
        System.out.println("Preco do kit completo apos remocao: R$ " + admin.getKitPrice(kitCompleto));

        System.out.println();

        TipoProduct iluminacao = new TipoProduct("T4", "Iluminacao");
        Product fitaLed = new Product("P5", iluminacao, "Fita LED RGB", "Fita LED 2 metros", 60.0, 25);
        catalogoProducts.add(fitaLed);

        List<Product> novosProdutos = new ArrayList<>();
        novosProdutos.add(headset);
        novosProdutos.add(fitaLed);

        List<Kit> novosKits = new ArrayList<>();
        novosKits.add(kitBasico);

        boolean clienteModificou = cliente.modifyKitProduct(kitCompleto, novosProdutos, novosKits);
        System.out.println("Cliente comum conseguiu modificar composicao do kit: " + clienteModificou);

        boolean adminModificou = admin.modifyKitProduct(kitCompleto, novosProdutos, novosKits);
        System.out.println("Admin conseguiu modificar composicao do kit: " + adminModificou);
        System.out.println("Preco final do kit completo: R$ " + admin.getKitPrice(kitCompleto));
        System.out.println("Composicao final do kit completo:");
        for (Product p : kitCompleto.getComposicao()) {
            System.out.println("- " + p.getNome() + " [" + p.getTipo().getNome() + "] - R$ " + p.getPreco());
        }
    }
}
