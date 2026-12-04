package componentes;

import java.util.List;
import java.util.Scanner;

import dao.ClienteDao;
import dao.PedidoDao;
import dao.ProdutoDao;
import dominio.Carrinho;
import dominio.Cliente;
import dominio.ItemPedido;
import dominio.Pedido;
import dominio.Produto;

// Menu interativo para gerenciamento do carrinho de compras e pedidos
public final class MenuPedido {

    private MenuPedido() {
    }

    public static void exibir(Scanner scanner, PedidoDao pedidoDao, ProdutoDao produtoDao,
            ClienteDao clienteDao, Carrinho carrinho) {
        int opcao;
        do {
            System.out.println("\n===== MENU CARRINHO E PEDIDOS =====");
            System.out.println("1 - Adicionar produto ao carrinho");
            System.out.println("2 - Ver carrinho");
            System.out.println("3 - Alterar quantidade no carrinho");
            System.out.println("4 - Remover item do carrinho");
            System.out.println("5 - Limpar carrinho");
            System.out.println("6 - Finalizar pedido");
            System.out.println("7 - Listar pedidos");
            System.out.println("8 - Buscar pedido");
            System.out.println("9 - Atualizar status do pedido");
            System.out.println("10 - Cancelar/Deletar pedido");
            System.out.println("0 - Voltar");
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    adicionarAoCarrinho(scanner, produtoDao, carrinho);
                    break;
                case 2:
                    verCarrinho(carrinho);
                    break;
                case 3:
                    alterarQuantidadeCarrinho(scanner, carrinho);
                    break;
                case 4:
                    removerItemCarrinho(scanner, carrinho);
                    break;
                case 5:
                    carrinho.limpar();
                    System.out.println("Carrinho limpo com sucesso!");
                    break;
                case 6:
                    finalizarPedido(scanner, pedidoDao, clienteDao, carrinho);
                    break;
                case 7:
                    listarPedidos(pedidoDao);
                    break;
                case 8:
                    buscarPedido(scanner, pedidoDao);
                    break;
                case 9:
                    atualizarStatusPedido(scanner, pedidoDao);
                    break;
                case 10:
                    cancelarPedido(scanner, pedidoDao);
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
    }

    private static void adicionarAoCarrinho(Scanner scanner, ProdutoDao produtoDao, Carrinho carrinho) {
        System.out.println("\n--- Produtos Disponiveis ---");
        List<Produto> produtos = produtoDao.listar();
        boolean temAtivo = false;
        for (int i = 0; i < produtos.size(); i++) {
            Produto p = produtos.get(i);
            if (p.isAtivo()) {
                System.out.println("[" + i + "] " + p.resumo());
                temAtivo = true;
            }
        }
        if (!temAtivo) {
            System.out.println("Nenhum produto disponivel para venda.");
            return;
        }

        int indice = lerInteiro(scanner, "Informe o indice do produto: ");
        Produto produto = produtoDao.buscar(indice);
        if (produto == null) {
            System.out.println("Produto nao encontrado ou inativo.");
            return;
        }

        int quantidade = lerInteiro(scanner, "Informe a quantidade: ");
        if (carrinho.adicionarItem(produto, quantidade)) {
            System.out.println("Item adicionado ao carrinho!");
        } else {
            System.out.println("Nao foi possivel adicionar. Verifique a quantidade e o estoque disponivel.");
        }
    }

    private static void verCarrinho(Carrinho carrinho) {
        System.out.println("\n--- Carrinho de Compras ---");
        if (carrinho.estaVazio()) {
            System.out.println("O carrinho esta vazio.");
            return;
        }
        List<ItemPedido> itens = carrinho.listarItens();
        for (int i = 0; i < itens.size(); i++) {
            System.out.println("[" + i + "] " + itens.get(i));
        }
        System.out.println("Subtotal: R$ " + String.format("%.2f", carrinho.calcularSubtotal()));
    }

    private static void alterarQuantidadeCarrinho(Scanner scanner, Carrinho carrinho) {
        verCarrinho(carrinho);
        if (carrinho.estaVazio()) {
            return;
        }
        int indice = lerInteiro(scanner, "Informe o indice do item no carrinho: ");
        int novaQuantidade = lerInteiro(scanner, "Nova quantidade (0 para remover): ");
        if (carrinho.atualizarQuantidade(indice, novaQuantidade)) {
            System.out.println("Carrinho atualizado com sucesso!");
        } else {
            System.out.println("Erro ao atualizar item. Verifique o indice e o estoque disponivel.");
        }
    }

    private static void removerItemCarrinho(Scanner scanner, Carrinho carrinho) {
        verCarrinho(carrinho);
        if (carrinho.estaVazio()) {
            return;
        }
        int indice = lerInteiro(scanner, "Informe o indice do item para remover: ");
        if (carrinho.removerItem(indice)) {
            System.out.println("Item removido do carrinho!");
        } else {
            System.out.println("Indice invalido.");
        }
    }

    private static void finalizarPedido(Scanner scanner, PedidoDao pedidoDao,
            ClienteDao clienteDao, Carrinho carrinho) {
        if (carrinho.estaVazio()) {
            System.out.println("Adicione itens ao carrinho antes de finalizar o pedido.");
            return;
        }

        verCarrinho(carrinho);

        System.out.println("\n--- Selecione o Cliente ---");
        List<Cliente> clientes = clienteDao.listar();
        boolean temCliente = false;
        for (int i = 0; i < clientes.size(); i++) {
            Cliente c = clientes.get(i);
            if (c.isAtivo()) {
                System.out.println("[" + i + "] " + c.resumo());
                temCliente = true;
            }
        }
        if (!temCliente) {
            System.out.println("Nenhum cliente ativo cadastrado. Cadastre um cliente primeiro.");
            return;
        }

        int indiceCliente = lerInteiro(scanner, "Informe o indice do cliente: ");
        Cliente cliente = clienteDao.buscar(indiceCliente);
        if (cliente == null) {
            System.out.println("Cliente nao encontrado ou inativo.");
            return;
        }

        System.out.println("Forma de pagamento:");
        System.out.println("1 - PIX");
        System.out.println("2 - Cartao");
        System.out.println("3 - Dinheiro");
        int opcaoPag = lerInteiro(scanner, "Escolha o pagamento: ");
        String formaPagamento;
        switch (opcaoPag) {
            case 1:
                formaPagamento = "PIX";
                break;
            case 2:
                formaPagamento = "Cartao";
                break;
            case 3:
                formaPagamento = "Dinheiro";
                break;
            default:
                System.out.println("Forma de pagamento invalida.");
                return;
        }

        double taxaEntrega = lerDouble(scanner, "Taxa de entrega (R$): ");
        if (taxaEntrega < 0) {
            System.out.println("Erro: a taxa de entrega nao pode ser negativa.");
            return;
        }

        Pedido pedido = pedidoDao.finalizarPedido(cliente, carrinho, taxaEntrega, formaPagamento);
        if (pedido != null) {
            System.out.println("Pedido finalizado com sucesso!");
            System.out.println(pedido);
        } else {
            System.out.println("Nao foi possivel finalizar o pedido. Verifique o estoque dos itens.");
        }
    }

    private static void listarPedidos(PedidoDao pedidoDao) {
        System.out.println("\n--- Lista de Pedidos Ativos ---");
        List<Pedido> lista = pedidoDao.listar();
        boolean encontrou = false;
        for (int i = 0; i < lista.size(); i++) {
            Pedido p = lista.get(i);
            if (p.isAtivo()) {
                System.out.println("[" + i + "] " + p.resumo());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum pedido ativo cadastrado.");
        }
    }

    private static void buscarPedido(Scanner scanner, PedidoDao pedidoDao) {
        System.out.println("\n--- Buscar Pedido ---");
        System.out.println("1 - Por indice");
        System.out.println("2 - Por cliente (nome ou CPF)");
        System.out.println("3 - Por status");
        int tipo = lerInteiro(scanner, "Escolha o tipo de busca: ");

        switch (tipo) {
            case 1:
                int indice = lerInteiro(scanner, "Informe o indice do pedido: ");
                Pedido p = pedidoDao.buscar(indice);
                if (p != null) {
                    System.out.println("[" + indice + "] " + p);
                } else {
                    System.out.println("Pedido nao encontrado ou cancelado.");
                }
                break;
            case 2:
                System.out.print("Digite o nome ou CPF do cliente: ");
                String termo = scanner.nextLine().trim();
                List<Pedido> porCliente = pedidoDao.buscarPorCliente(termo);
                if (porCliente.isEmpty()) {
                    System.out.println("Nenhum pedido encontrado para esse cliente.");
                } else {
                    for (Pedido item : porCliente) {
                        System.out.println("- " + item);
                    }
                }
                break;
            case 3:
                String status = escolherStatus(scanner);
                if (status == null) {
                    return;
                }
                List<Pedido> porStatus = pedidoDao.buscarPorStatus(status);
                if (porStatus.isEmpty()) {
                    System.out.println("Nenhum pedido encontrado com status: " + status);
                } else {
                    for (Pedido item : porStatus) {
                        System.out.println("- " + item.resumo());
                    }
                }
                break;
            default:
                System.out.println("Opcao de busca invalida.");
        }
    }

    private static void atualizarStatusPedido(Scanner scanner, PedidoDao pedidoDao) {
        listarPedidos(pedidoDao);
        int indice = lerInteiro(scanner, "Informe o indice do pedido para atualizar status: ");
        if (pedidoDao.buscar(indice) == null) {
            System.out.println("Pedido nao encontrado ou inativo.");
            return;
        }

        String novoStatus = escolherStatus(scanner);
        if (novoStatus == null) {
            return;
        }

        if (pedidoDao.atualizarStatus(indice, novoStatus)) {
            System.out.println("Status atualizado para: " + novoStatus);
        } else {
            System.out.println("Nao foi possivel atualizar. Pedidos entregues ou cancelados nao podem ser alterados.");
        }
    }

    private static void cancelarPedido(Scanner scanner, PedidoDao pedidoDao) {
        listarPedidos(pedidoDao);
        int indice = lerInteiro(scanner, "Informe o indice do pedido para cancelar: ");
        if (pedidoDao.buscar(indice) == null) {
            System.out.println("Pedido nao encontrado ou ja cancelado.");
            return;
        }
        pedidoDao.deletar(indice);
        System.out.println("Pedido cancelado (desativado) e estoque devolvido com sucesso!");
    }

    private static String escolherStatus(Scanner scanner) {
        System.out.println("Selecione o status:");
        System.out.println("1 - Pendente");
        System.out.println("2 - Em preparo");
        System.out.println("3 - Saiu para entrega");
        System.out.println("4 - Entregue");
        System.out.println("5 - Cancelado");
        int opcao = lerInteiro(scanner, "Opcao de status: ");
        switch (opcao) {
            case 1:
                return "Pendente";
            case 2:
                return "Em preparo";
            case 3:
                return "Saiu para entrega";
            case 4:
                return "Entregue";
            case 5:
                return "Cancelado";
            default:
                System.out.println("Status invalido.");
                return null;
        }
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

    private static double lerDouble(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String entrada = scanner.nextLine().trim().replace(",", ".");
            try {
                return Double.parseDouble(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero decimal valido.");
            }
        }
    }
}
