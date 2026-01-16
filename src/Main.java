

// Main.java
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Estoque estoque = new Estoque(10); // estoque inicial 10
        Thread[] clientes = new Thread[15];  // 15 clientes

        for (int i = 0; i < 15; i++) {
            clientes[i] = new Thread(new Cliente(i + 1, estoque));
            clientes[i].start();
            Thread.sleep(1000); // intervalo entre as compras
        }

        // Esperar todos os clientes terminarem
        for (Thread t : clientes) {
            t.join();
        }

        System.out.println("Quantidade final em estoque: " + estoque.getQuantidade());
    }
}
