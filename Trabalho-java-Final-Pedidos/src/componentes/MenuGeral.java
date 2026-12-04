package componentes;

import java.time.LocalDate;
import java.util.Scanner;

import dao.ClienteDao;
import dao.PedidoDao;
import dao.ProdutoDao;
import dominio.Carrinho;
import dominio.Cliente;
import dominio.Endereco;
import dominio.Produto;

// Menu principal que integra todos os modulos do sistema de pedidos
public final class MenuGeral {

    private MenuGeral() {
    }

    public static void exibir() {
        Scanner scanner = new Scanner(System.in);
        ProdutoDao produtoDao = new ProdutoDao();
        ClienteDao clienteDao = new ClienteDao();
        PedidoDao pedidoDao = new PedidoDao();
        Carrinho carrinho = new Carrinho();

        carregarDadosIniciais(produtoDao, clienteDao);

        int opcao;
        do {
            System.out.println("\n===== MENU GERAL =====");
            System.out.println("1 - Clientes");
            System.out.println("2 - Produtos");
            System.out.println("3 - Carrinho e Pedidos");
            System.out.println("0 - Sair");
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    MenuCliente.exibir(scanner, clienteDao);
                    break;
                case 2:
                    MenuProduto.exibir(scanner, produtoDao);
                    break;
                case 3:
                    MenuPedido.exibir(scanner, pedidoDao, produtoDao, clienteDao, carrinho);
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);

        scanner.close();
    }

    // Carrega alguns produtos e clientes de exemplo para facilitar os testes
    private static void carregarDadosIniciais(ProdutoDao produtoDao, ClienteDao clienteDao) {
        LocalDate hoje = LocalDate.now();

        produtoDao.salvar(new Produto(
                "X-Burger Artesanal",
                "Lanche",
                "Burger House",
                "Pao brioche, carne 180g e queijo cheddar",
                29.90,
                15,
                hoje,
                "Sistema"));

        produtoDao.salvar(new Produto(
                "Pizza Calabresa G",
                "Pizza",
                "Pizzaria Bella Massa",
                "Molho de tomate, mussarela, calabresa e cebola",
                54.90,
                10,
                hoje,
                "Sistema"));

        produtoDao.salvar(new Produto(
                "Refrigerante Lata 350ml",
                "Bebida",
                "Burger House",
                "Refrigerante gelado",
                6.50,
                30,
                hoje,
                "Sistema"));

        produtoDao.salvar(new Produto(
                "Pudim de Leite",
                "Sobremesa",
                "Doce Sabor",
                "Fatia generosa com calda de caramelo",
                12.00,
                12,
                hoje,
                "Sistema"));

        clienteDao.salvar(new Cliente(
                "Joao Silva",
                "12345678901",
                "joao@email.com",
                "(45) 99911-2233",
                new Endereco("Av. Brasil", 1200, "Centro", "Cascavel"),
                hoje,
                "Sistema"));

        clienteDao.salvar(new Cliente(
                "Maria Oliveira",
                "98765432100",
                "maria@email.com",
                "(45) 99822-3344",
                new Endereco("Rua Parana", 450, "Coqueiral", "Cascavel"),
                hoje,
                "Sistema"));
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero inteiro valido.");
            }
        }
    }
}
