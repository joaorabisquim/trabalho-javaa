package dominio;

import java.time.LocalDate;

// Produto fisico do catalogo (estilo aplicativo de entregas / iFood)
public class Produto extends Base {

    private String nome;
    private String categoria;
    private String restaurante;
    private String descricao;
    private double preco;
    private int quantidade;

    public Produto() {
        super();
    }

    public Produto(String nome, String categoria, String restaurante, String descricao,
            double preco, int quantidade, LocalDate dataCriacao, String criadoPor) {
        super(dataCriacao, criadoPor);
        this.nome = nome;
        this.categoria = categoria;
        this.restaurante = restaurante;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getRestaurante() {
        return restaurante;
    }

    public void setRestaurante(String restaurante) {
        this.restaurante = restaurante;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco > 0) {
            this.preco = preco;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        }
    }

    public boolean baixarEstoque(int qtd) {
        if (qtd > 0 && this.quantidade >= qtd) {
            this.quantidade -= qtd;
            return true;
        }
        return false;
    }

    public void reporEstoque(int qtd) {
        if (qtd > 0) {
            this.quantidade += qtd;
        }
    }

    @Override
    public String resumo() {
        return String.format("%s (%s) - %s | R$ %.2f | Estoque: %d",
                nome, categoria, restaurante, preco, quantidade);
    }

    @Override
    public String toString() {
        return "Produto{nome='" + nome + "', categoria='" + categoria + "', restaurante='" + restaurante
                + "', descricao='" + descricao + "', preco=" + String.format("R$ %.2f", preco)
                + ", quantidade=" + quantidade + ", ativo=" + isAtivo() + "}";
    }
}
