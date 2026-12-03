package dao;

import java.util.ArrayList;
import java.util.List;

import dominio.Produto;
import interfaces.Crud;

// DAO responsavel pelo cadastro e busca de produtos em memoria
public class ProdutoDao implements Crud<Produto> {

    private List<Produto> listaProdutos = new ArrayList<>();

    @Override
    public void salvar(Produto objeto) {
        if (objeto != null) {
            listaProdutos.add(objeto);
        }
    }

    @Override
    public List<Produto> listar() {
        return listaProdutos;
    }

    @Override
    public Produto buscar(int indice) {
        if (indice >= 0 && indice < listaProdutos.size() && listaProdutos.get(indice).isAtivo()) {
            return listaProdutos.get(indice);
        }
        return null;
    }

    @Override
    public void atualizar(int indice, Produto objeto) {
        if (indice >= 0 && indice < listaProdutos.size()
                && listaProdutos.get(indice).isAtivo()
                && objeto != null) {
            listaProdutos.set(indice, objeto);
        }
    }

    @Override
    public void deletar(int indice) {
        if (indice >= 0 && indice < listaProdutos.size()) {
            listaProdutos.get(indice).setAtivo(false);
        }
    }

    // Busca produtos ativos cujo nome contem o termo informado
    public List<Produto> buscarPorNome(String termo) {
        List<Produto> encontrados = new ArrayList<>();
        if (termo == null) {
            return encontrados;
        }
        String busca = termo.toLowerCase();
        for (Produto p : listaProdutos) {
            if (p.isAtivo() && p.getNome() != null && p.getNome().toLowerCase().contains(busca)) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }

    // Busca produtos ativos cuja categoria contem o texto informado
    public List<Produto> buscarPorCategoria(String categoria) {
        List<Produto> encontrados = new ArrayList<>();
        if (categoria == null) {
            return encontrados;
        }
        String busca = categoria.toLowerCase();
        for (Produto p : listaProdutos) {
            if (p.isAtivo() && p.getCategoria() != null && p.getCategoria().toLowerCase().contains(busca)) {
                encontrados.add(p);
            }
        }
        return encontrados;
    }
}
