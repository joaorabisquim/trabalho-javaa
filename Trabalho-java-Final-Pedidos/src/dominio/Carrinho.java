package dominio;

import java.util.ArrayList;
import java.util.List;

// Carrinho de compras em memoria antes de finalizar o pedido
public class Carrinho {

    private List<ItemPedido> itens = new ArrayList<>();

    // Adiciona um produto ao carrinho validando se esta ativo e se ha estoque
    public boolean adicionarItem(Produto produto, int quantidade) {
        if (produto == null || !produto.isAtivo() || quantidade <= 0) {
            return false;
        }

        // Se o produto ja estiver no carrinho, soma a quantidade validando estoque total
        for (ItemPedido item : itens) {
            if (item.getProduto() == produto) {
                int novaQuantidade = item.getQuantidade() + quantidade;
                if (novaQuantidade > produto.getQuantidade()) {
                    return false;
                }
                item.setQuantidade(novaQuantidade);
                return true;
            }
        }

        if (quantidade > produto.getQuantidade()) {
            return false;
        }

        itens.add(new ItemPedido(produto, quantidade));
        return true;
    }

    public List<ItemPedido> listarItens() {
        return itens;
    }

    public ItemPedido buscarItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            return itens.get(indice);
        }
        return null;
    }

    // Atualiza quantidade do item ou remove se novaQuantidade <= 0
    public boolean atualizarQuantidade(int indice, int novaQuantidade) {
        if (indice < 0 || indice >= itens.size()) {
            return false;
        }

        if (novaQuantidade <= 0) {
            itens.remove(indice);
            return true;
        }

        ItemPedido item = itens.get(indice);
        Produto produto = item.getProduto();
        if (produto == null || !produto.isAtivo() || novaQuantidade > produto.getQuantidade()) {
            return false;
        }

        item.setQuantidade(novaQuantidade);
        return true;
    }

    public boolean removerItem(int indice) {
        if (indice >= 0 && indice < itens.size()) {
            itens.remove(indice);
            return true;
        }
        return false;
    }

    public void limpar() {
        itens.clear();
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public double calcularSubtotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }
}
