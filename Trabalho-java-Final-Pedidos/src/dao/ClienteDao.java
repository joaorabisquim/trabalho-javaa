package dao;

import java.util.ArrayList;
import java.util.List;

import dominio.Cliente;
import interfaces.Crud;

// DAO responsavel pelo cadastro e busca de clientes em memoria
public class ClienteDao implements Crud<Cliente> {

    private List<Cliente> listaClientes = new ArrayList<>();

    @Override
    public void salvar(Cliente objeto) {
        if (objeto != null) {
            listaClientes.add(objeto);
        }
    }

    @Override
    public List<Cliente> listar() {
        return listaClientes;
    }

    @Override
    public Cliente buscar(int indice) {
        if (indice >= 0 && indice < listaClientes.size() && listaClientes.get(indice).isAtivo()) {
            return listaClientes.get(indice);
        }
        return null;
    }

    @Override
    public void atualizar(int indice, Cliente objeto) {
        if (indice >= 0 && indice < listaClientes.size()
                && listaClientes.get(indice).isAtivo()
                && objeto != null) {
            listaClientes.set(indice, objeto);
        }
    }

    @Override
    public void deletar(int indice) {
        if (indice >= 0 && indice < listaClientes.size()) {
            listaClientes.get(indice).setAtivo(false);
        }
    }

    // Busca cliente ativo pelo CPF comparando apenas os digitos
    public Cliente buscarPorCpf(String cpf) {
        String alvo = limparCpf(cpf);
        if (alvo.isEmpty()) {
            return null;
        }
        for (Cliente c : listaClientes) {
            if (c.isAtivo() && limparCpf(c.getCpf()).equals(alvo)) {
                return c;
            }
        }
        return null;
    }

    // Busca clientes ativos cujo nome contem o termo informado
    public List<Cliente> buscarPorNome(String termo) {
        List<Cliente> encontrados = new ArrayList<>();
        if (termo == null) {
            return encontrados;
        }
        String busca = termo.toLowerCase();
        for (Cliente c : listaClientes) {
            if (c.isAtivo() && c.getNome() != null && c.getNome().toLowerCase().contains(busca)) {
                encontrados.add(c);
            }
        }
        return encontrados;
    }

    public boolean existeCpf(String cpf) {
        return buscarPorCpf(cpf) != null;
    }

    private String limparCpf(String cpf) {
        if (cpf == null) {
            return "";
        }
        return cpf.replaceAll("\\D", "");
    }
}
