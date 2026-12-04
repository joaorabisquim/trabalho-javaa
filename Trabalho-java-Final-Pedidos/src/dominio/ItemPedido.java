package dominio;

// Item individual dentro do carrinho ou de um pedido
public class ItemPedido {

    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido() {
    }

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = (produto != null) ? produto.getPreco() : 0.0;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade > 0) {
            this.quantidade = quantidade;
        }
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public void setPrecoUnitario(double precoUnitario) {
        if (precoUnitario >= 0) {
            this.precoUnitario = precoUnitario;
        }
    }

    public double calcularSubtotal() {
        return precoUnitario * quantidade;
    }

    @Override
    public String toString() {
        String nomeProduto = (produto != null) ? produto.getNome() : "Produto";
        return nomeProduto + " x" + quantidade
                + " | Unit: R$ " + String.format("%.2f", precoUnitario)
                + " | Subtotal: R$ " + String.format("%.2f", calcularSubtotal());
    }
}
