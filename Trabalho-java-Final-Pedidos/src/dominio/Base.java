package dominio;

import java.time.LocalDate;

// Classe abstrata base para as entidades do sistema
public abstract class Base {

    private LocalDate dataCriacao;
    private String criadoPor;
    private boolean ativo;

    public Base() {
        this.dataCriacao = LocalDate.now();
        this.ativo = true;
    }

    public Base(LocalDate dataCriacao, String criadoPor) {
        this.dataCriacao = dataCriacao;
        this.criadoPor = criadoPor;
        this.ativo = true;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public String getCriadoPor() {
        return criadoPor;
    }

    public void setCriadoPor(String criadoPor) {
        this.criadoPor = criadoPor;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }

    // Cada classe filha monta seu proprio texto resumido
    public abstract String resumo();
}
