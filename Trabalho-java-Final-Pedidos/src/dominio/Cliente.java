package dominio;

import java.time.LocalDate;

// Cliente cadastrado para realizar pedidos no sistema
public class Cliente extends Base {

    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private Endereco endereco;

    public Cliente() {
        super();
    }

    public Cliente(String nome, String cpf, String email, String telefone,
            Endereco endereco, LocalDate dataCriacao, String criadoPor) {
        super(dataCriacao, criadoPor);
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.telefone = telefone;
        this.endereco = endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

    @Override
    public String resumo() {
        String cidade = (endereco != null && endereco.getCidade() != null) ? endereco.getCidade() : "Sem endereco";
        return nome + " | CPF: " + cpf + " | Tel: " + telefone + " | " + cidade;
    }

    @Override
    public String toString() {
        return "Cliente{nome='" + nome + "', cpf='" + cpf + "', email='" + email
                + "', telefone='" + telefone + "', endereco=" + endereco + ", ativo=" + isAtivo() + "}";
    }
}
