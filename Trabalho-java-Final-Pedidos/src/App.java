import java.time.LocalDate;

import dominio.Produto;

public class App {
    public static void main(String[] args) {
        System.out.println("===== SISTEMA DE GESTAO DE PEDIDOS =====");

        // Teste inicial do modelo de produto (estilo delivery)
        Produto p1 = new Produto(
                "X-Burger Artesanal",
                "Lanche",
                "Burger House",
                "Pao brioche, carne 180g e queijo cheddar",
                29.90,
                15,
                LocalDate.now(),
                "Sistema");

        Produto p2 = new Produto(
                "Refrigerante Lata 350ml",
                "Bebida",
                "Burger House",
                "Refrigerante gelado",
                6.50,
                30,
                LocalDate.now(),
                "Sistema");

        System.out.println(p1.resumo());
        System.out.println(p2.resumo());
    }
}
