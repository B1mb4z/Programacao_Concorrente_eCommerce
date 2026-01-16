

// Estoque.java
public class Estoque {
    private int quantidade;

    public Estoque(int quantidadeInicial) {
        this.quantidade = quantidadeInicial;
    }

    // Método sincronizado para evitar que o estoque fique negativo
    public synchronized boolean comprarProduto() {
        if (quantidade > 0) {
            quantidade--;
            return true;
        } else {
            return false;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }
}
