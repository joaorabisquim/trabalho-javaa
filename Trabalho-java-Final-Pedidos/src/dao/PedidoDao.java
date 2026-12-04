package dao;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dominio.Carrinho;
import dominio.Cliente;
import dominio.ItemPedido;
import dominio.Pedido;
import dominio.Produto;
import interfaces.Crud;

// DAO responsavel pelo processamento e armazenamento de pedidos em memoria
public class PedidoDao implements Crud<Pedido> {

    private List<Pedido> listaPedidos = new ArrayList<>();

    @Override
    public void salvar(Pedido objeto) {
        if (objeto != null) {
            listaPedidos.add(objeto);
        }
    }

    @Override
    public List<Pedido> listar() {
        return listaPedidos;
    }

    @Override
    public Pedido buscar(int indice) {
        if (indice >= 0 && indice < listaPedidos.size() && listaPedidos.get(indice).isAtivo()) {
            return listaPedidos.get(indice);
        }
        return null;
    }

    @Override
    public void atualizar(int indice, Pedido objeto) {
        if (indice >= 0 && indice < listaPedidos.size()
                && listaPedidos.get(indice).isAtivo()
                && objeto != null) {
            listaPedidos.set(indice, objeto);
        }
    }

    // Cancelamento logico: muda status para Cancelado, desativa e devolve estoque
    @Override
    public void deletar(int indice) {
        if (indice >= 0 && indice < listaPedidos.size()) {
            Pedido pedido = listaPedidos.get(indice);
            if (pedido.isAtivo()) {
                pedido.setStatus("Cancelado");
                pedido.setAtivo(false);
                if (pedido.getItens() != null) {
                    for (ItemPedido item : pedido.getItens()) {
                        if (item.getProduto() != null) {
                            item.getProduto().reporEstoque(item.getQuantidade());
                        }
                    }
                }
            }
        }
    }

    // Valida cliente, carrinho e estoque, baixa estoque, cria o pedido e limpa o carrinho
    public Pedido finalizarPedido(Cliente cliente, Carrinho carrinho, double taxaEntrega, String formaPagamento) {
        if (cliente == null || !cliente.isAtivo()) {
            return null;
        }
        if (carrinho == null || carrinho.estaVazio()) {
            return null;
        }
        if (taxaEntrega < 0 || formaPagamento == null || formaPagamento.trim().isEmpty()) {
            return null;
        }

        List<ItemPedido> itens = carrinho.listarItens();
        for (ItemPedido item : itens) {
            Produto produto = item.getProduto();
            if (produto == null || !produto.isAtivo()
                    || item.getQuantidade() <= 0
                    || produto.getQuantidade() < item.getQuantidade()) {
                return null;
            }
        }

        for (ItemPedido item : itens) {
            item.getProduto().baixarEstoque(item.getQuantidade());
        }

        Pedido pedido = new Pedido(
                cliente,
                itens,
                taxaEntrega,
                formaPagamento,
                LocalDate.now(),
                "Sistema");

        salvar(pedido);
        carrinho.limpar();
        return pedido;
    }

    // Atualiza o status do pedido, bloqueando alteracao se ja entregue ou cancelado
    public boolean atualizarStatus(int indice, String novoStatus) {
        Pedido pedido = buscar(indice);
        if (pedido == null || novoStatus == null || novoStatus.trim().isEmpty()) {
            return false;
        }

        String statusAtual = pedido.getStatus();
        if ("Entregue".equalsIgnoreCase(statusAtual) || "Cancelado".equalsIgnoreCase(statusAtual)) {
            return false;
        }

        if ("Cancelado".equalsIgnoreCase(novoStatus.trim())) {
            deletar(indice);
            return true;
        }

        pedido.setStatus(novoStatus.trim());
        return true;
    }

    // Busca pedidos ativos pelo nome ou CPF do cliente
    public List<Pedido> buscarPorCliente(String termo) {
        List<Pedido> encontrados = new ArrayList<>();
        if (termo == null || termo.trim().isEmpty()) {
            return encontrados;
        }

        String buscaTexto = termo.trim().toLowerCase();
        String buscaDigitos = termo.replaceAll("\\D", "");

        for (Pedido p : listaPedidos) {
            if (p.isAtivo() && p.getCliente() != null) {
                Cliente c = p.getCliente();
                boolean bateNome = c.getNome() != null && c.getNome().toLowerCase().contains(buscaTexto);
                boolean bateCpf = false;
                if (c.getCpf() != null) {
                    String cpfDigitos = c.getCpf().replaceAll("\\D", "");
                    if (!buscaDigitos.isEmpty() && cpfDigitos.contains(buscaDigitos)) {
                        bateCpf = true;
                    } else if (c.getCpf().toLowerCase().contains(buscaTexto)) {
                        bateCpf = true;
                    }
                }
                if (bateNome || bateCpf) {
                    encontrados.add(p);
                }
            }
        }
        return encontrados;
    }

    // Busca pedidos pelo status informado
    public List<Pedido> buscarPorStatus(String status) {
        List<Pedido> encontrados = new ArrayList<>();
        if (status == null || status.trim().isEmpty()) {
            return encontrados;
        }

        String alvo = status.trim();
        for (Pedido p : listaPedidos) {
            if (p.getStatus() != null && p.getStatus().equalsIgnoreCase(alvo)) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }
}
