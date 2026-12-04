package dominio;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

// Pedido finalizado por um cliente com itens, pagamento, entrega e status
public class Pedido extends Base {

    private Cliente cliente;
    private List<ItemPedido> itens;
    private double taxaEntrega;
    private double valorTotal;
    private String formaPagamento;
    private String status;

    public Pedido() {
        super();
        this.itens = new ArrayList<>();
        this.status = "Pendente";
    }

    public Pedido(Cliente cliente, List<ItemPedido> itens, double taxaEntrega,
            String formaPagamento, LocalDate dataCriacao, String criadoPor) {
        super(dataCriacao, criadoPor);
        this.cliente = cliente;
        this.itens = (itens != null) ? new ArrayList<>(itens) : new ArrayList<>();
        this.taxaEntrega = (taxaEntrega >= 0) ? taxaEntrega : 0.0;
        this.formaPagamento = formaPagamento;
        this.status = "Pendente";
        this.valorTotal = calcularValorTotal();
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = (itens != null) ? new ArrayList<>(itens) : new ArrayList<>();
        this.valorTotal = calcularValorTotal();
    }

    public double getTaxaEntrega() {
        return taxaEntrega;
    }

    public void setTaxaEntrega(double taxaEntrega) {
        if (taxaEntrega >= 0) {
            this.taxaEntrega = taxaEntrega;
            this.valorTotal = calcularValorTotal();
        }
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        if (valorTotal >= 0) {
            this.valorTotal = valorTotal;
        }
    }

    public String getFormaPagamento() {
        return formaPagamento;
    }

    public void setFormaPagamento(String formaPagamento) {
        this.formaPagamento = formaPagamento;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // Soma o subtotal de todos os itens mais a taxa de entrega
    private double calcularValorTotal() {
        double soma = 0.0;
        if (itens != null) {
            for (ItemPedido item : itens) {
                soma += item.calcularSubtotal();
            }
        }
        return soma + taxaEntrega;
    }

    @Override
    public String resumo() {
        String nomeCliente = (cliente != null && cliente.getNome() != null) ? cliente.getNome() : "Sem cliente";
        return "Cliente: " + nomeCliente + " | Status: " + status
                + " | Pagamento: " + formaPagamento
                + " | Total: R$ " + String.format("%.2f", valorTotal);
    }

    @Override
    public String toString() {
        String nomeCliente = (cliente != null && cliente.getNome() != null) ? cliente.getNome() : "Sem cliente";
        String texto = "Pedido{"
                + "cliente='" + nomeCliente + "'"
                + ", status='" + status + "'"
                + ", formaPagamento='" + formaPagamento + "'"
                + ", taxaEntrega=R$ " + String.format("%.2f", taxaEntrega)
                + ", valorTotal=R$ " + String.format("%.2f", valorTotal)
                + ", itens=[";
        if (itens != null) {
            for (int i = 0; i < itens.size(); i++) {
                texto += itens.get(i).toString();
                if (i < itens.size() - 1) {
                    texto += "; ";
                }
            }
        }
        texto += "], ativo=" + isAtivo() + "}";
        return texto;
    }
}
