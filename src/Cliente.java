
// Cliente.java
public class Cliente implements Runnable {
    private int id;
    private Estoque estoque;

    public Cliente(int id, Estoque estoque) {
        this.id = id;
        this.estoque = estoque;
    }

    @Override
    public void run() {
        if (estoque.comprarProduto()) {
            System.out.println("Cliente " + id + " comprou o produto com sucesso.");
        } else {
            System.out.println("Cliente " + id + " tentou comprar, mas o produto está fora de estoque.");
        }
    }
}
