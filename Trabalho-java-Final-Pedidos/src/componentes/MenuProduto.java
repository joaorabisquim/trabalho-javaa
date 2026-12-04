package componentes;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import dao.ProdutoDao;
import dominio.Produto;

// Menu interativo para gerenciamento do catalogo de produtos
public final class MenuProduto {

    private MenuProduto() {
    }

    public static void exibir(Scanner scanner, ProdutoDao dao) {
        int opcao;
        do {
            System.out.println("\n===== MENU PRODUTOS =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Deletar produto");
            System.out.println("0 - Voltar");
            opcao = lerInteiro(scanner, "Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrar(scanner, dao);
                    break;
                case 2:
                    listar(dao);
                    break;
                case 3:
                    buscar(scanner, dao);
                    break;
                case 4:
                    atualizar(scanner, dao);
                    break;
                case 5:
                    deletar(scanner, dao);
                    break;
                case 0:
                    System.out.println("Voltando ao menu principal...");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
    }

    private static void cadastrar(Scanner scanner, ProdutoDao dao) {
        System.out.println("\n--- Cadastrar Produto ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Erro: o nome nao pode ser vazio.");
            return;
        }

        System.out.print("Categoria (ex: Lanche, Pizza, Bebida, Sobremesa): ");
        String categoria = scanner.nextLine().trim();
        if (categoria.isEmpty()) {
            System.out.println("Erro: a categoria nao pode ser vazia.");
            return;
        }

        System.out.print("Restaurante: ");
        String restaurante = scanner.nextLine().trim();
        if (restaurante.isEmpty()) {
            System.out.println("Erro: o restaurante nao pode ser vazio.");
            return;
        }

        System.out.print("Descricao: ");
        String descricao = scanner.nextLine().trim();

        double preco = lerDouble(scanner, "Preco (R$): ");
        if (preco <= 0) {
            System.out.println("Erro: o preco deve ser maior que zero.");
            return;
        }

        int quantidade = lerInteiro(scanner, "Quantidade em estoque: ");
        if (quantidade < 0) {
            System.out.println("Erro: a quantidade nao pode ser negativa.");
            return;
        }

        Produto produto = new Produto(nome, categoria, restaurante, descricao,
                preco, quantidade, LocalDate.now(), "Sistema");
        dao.salvar(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void listar(ProdutoDao dao) {
        System.out.println("\n--- Lista de Produtos Ativos ---");
        List<Produto> lista = dao.listar();
        boolean encontrou = false;
        for (int i = 0; i < lista.size(); i++) {
            Produto p = lista.get(i);
            if (p.isAtivo()) {
                System.out.println("[" + i + "] " + p.resumo());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum produto ativo cadastrado.");
        }
    }

    private static void buscar(Scanner scanner, ProdutoDao dao) {
        System.out.println("\n--- Buscar Produto ---");
        System.out.println("1 - Por indice");
        System.out.println("2 - Por nome");
        System.out.println("3 - Por categoria");
        int tipo = lerInteiro(scanner, "Escolha o tipo de busca: ");

        switch (tipo) {
            case 1:
                int indice = lerInteiro(scanner, "Informe o indice do produto: ");
                Produto p = dao.buscar(indice);
                if (p != null) {
                    System.out.println("[" + indice + "] " + p);
                } else {
                    System.out.println("Produto nao encontrado.");
                }
                break;
            case 2:
                System.out.print("Digite o nome (ou parte dele): ");
                String termo = scanner.nextLine().trim();
                List<Produto> porNome = dao.buscarPorNome(termo);
                if (porNome.isEmpty()) {
                    System.out.println("Nenhum produto encontrado com esse nome.");
                } else {
                    for (Produto item : porNome) {
                        System.out.println("- " + item.resumo());
                    }
                }
                break;
            case 3:
                System.out.print("Digite a categoria: ");
                String categoria = scanner.nextLine().trim();
                List<Produto> porCategoria = dao.buscarPorCategoria(categoria);
                if (porCategoria.isEmpty()) {
                    System.out.println("Nenhum produto encontrado nessa categoria.");
                } else {
                    for (Produto item : porCategoria) {
                        System.out.println("- " + item.resumo());
                    }
                }
                break;
            default:
                System.out.println("Opcao de busca invalida.");
        }
    }

    private static void atualizar(Scanner scanner, ProdutoDao dao) {
        listar(dao);
        int indice = lerInteiro(scanner, "Informe o indice do produto para atualizar: ");
        Produto existente = dao.buscar(indice);
        if (existente == null) {
            System.out.println("Produto nao encontrado ou inativo.");
            return;
        }

        System.out.print("Novo nome (" + existente.getNome() + "): ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Erro: o nome nao pode ser vazio.");
            return;
        }

        System.out.print("Nova categoria (" + existente.getCategoria() + "): ");
        String categoria = scanner.nextLine().trim();
        if (categoria.isEmpty()) {
            System.out.println("Erro: a categoria nao pode ser vazia.");
            return;
        }

        System.out.print("Novo restaurante (" + existente.getRestaurante() + "): ");
        String restaurante = scanner.nextLine().trim();
        if (restaurante.isEmpty()) {
            System.out.println("Erro: o restaurante nao pode ser vazio.");
            return;
        }

        System.out.print("Nova descricao: ");
        String descricao = scanner.nextLine().trim();

        double preco = lerDouble(scanner, "Novo preco (R$): ");
        if (preco <= 0) {
            System.out.println("Erro: o preco deve ser maior que zero.");
            return;
        }

        int quantidade = lerInteiro(scanner, "Nova quantidade em estoque: ");
        if (quantidade < 0) {
            System.out.println("Erro: a quantidade nao pode ser negativa.");
            return;
        }

        Produto atualizado = new Produto(nome, categoria, restaurante, descricao,
                preco, quantidade, existente.getDataCriacao(), existente.getCriadoPor());
        dao.atualizar(indice, atualizado);
        System.out.println("Produto atualizado com sucesso!");
    }

    private static void deletar(Scanner scanner, ProdutoDao dao) {
        listar(dao);
        int indice = lerInteiro(scanner, "Informe o indice do produto para deletar: ");
        if (dao.buscar(indice) == null) {
            System.out.println("Produto nao encontrado ou ja inativo.");
            return;
        }
        dao.deletar(indice);
        System.out.println("Produto removido (desativado) com sucesso!");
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
