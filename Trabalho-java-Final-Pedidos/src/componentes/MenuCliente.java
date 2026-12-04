package componentes;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import dao.ClienteDao;
import dominio.Cliente;
import dominio.Endereco;

// Menu interativo para gerenciamento de clientes
public final class MenuCliente {

    private MenuCliente() {
    }

    public static void exibir(Scanner scanner, ClienteDao dao) {
        int opcao;
        do {
            System.out.println("\n===== MENU CLIENTES =====");
            System.out.println("1 - Cadastrar cliente");
            System.out.println("2 - Listar clientes");
            System.out.println("3 - Buscar cliente");
            System.out.println("4 - Atualizar cliente");
            System.out.println("5 - Deletar cliente");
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

    private static void cadastrar(Scanner scanner, ClienteDao dao) {
        System.out.println("\n--- Cadastrar Cliente ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Erro: o nome nao pode ser vazio.");
            return;
        }

        System.out.print("CPF (11 digitos): ");
        String cpf = scanner.nextLine().trim();
        String cpfDigitos = cpf.replaceAll("\\D", "");
        if (cpfDigitos.length() != 11) {
            System.out.println("Erro: o CPF deve conter exatamente 11 digitos.");
            return;
        }
        if (dao.existeCpf(cpf)) {
            System.out.println("Erro: ja existe um cliente ativo com esse CPF.");
            return;
        }

        System.out.print("E-mail: ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty() || !email.contains("@")) {
            System.out.println("Erro: informe um e-mail valido contendo @.");
            return;
        }

        System.out.print("Telefone: ");
        String telefone = scanner.nextLine().trim();
        if (telefone.isEmpty()) {
            System.out.println("Erro: o telefone nao pode ser vazio.");
            return;
        }

        Endereco endereco = lerEndereco(scanner);
        if (endereco == null) {
            return;
        }

        Cliente cliente = new Cliente(nome, cpf, email, telefone, endereco, LocalDate.now(), "Sistema");
        dao.salvar(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void listar(ClienteDao dao) {
        System.out.println("\n--- Lista de Clientes Ativos ---");
        List<Cliente> lista = dao.listar();
        boolean encontrou = false;
        for (int i = 0; i < lista.size(); i++) {
            Cliente c = lista.get(i);
            if (c.isAtivo()) {
                System.out.println("[" + i + "] " + c.resumo());
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum cliente ativo cadastrado.");
        }
    }

    private static void buscar(Scanner scanner, ClienteDao dao) {
        System.out.println("\n--- Buscar Cliente ---");
        System.out.println("1 - Por indice");
        System.out.println("2 - Por CPF");
        System.out.println("3 - Por nome");
        int tipo = lerInteiro(scanner, "Escolha o tipo de busca: ");

        switch (tipo) {
            case 1:
                int indice = lerInteiro(scanner, "Informe o indice do cliente: ");
                Cliente c = dao.buscar(indice);
                if (c != null) {
                    System.out.println("[" + indice + "] " + c);
                } else {
                    System.out.println("Cliente nao encontrado.");
                }
                break;
            case 2:
                System.out.print("Informe o CPF: ");
                String cpf = scanner.nextLine().trim();
                Cliente porCpf = dao.buscarPorCpf(cpf);
                if (porCpf != null) {
                    System.out.println(porCpf);
                } else {
                    System.out.println("Nenhum cliente encontrado com esse CPF.");
                }
                break;
            case 3:
                System.out.print("Informe o nome (ou parte dele): ");
                String termo = scanner.nextLine().trim();
                List<Cliente> porNome = dao.buscarPorNome(termo);
                if (porNome.isEmpty()) {
                    System.out.println("Nenhum cliente encontrado com esse nome.");
                } else {
                    for (Cliente item : porNome) {
                        System.out.println("- " + item.resumo());
                    }
                }
                break;
            default:
                System.out.println("Opcao de busca invalida.");
        }
    }

    private static void atualizar(Scanner scanner, ClienteDao dao) {
        listar(dao);
        int indice = lerInteiro(scanner, "Informe o indice do cliente para atualizar: ");
        Cliente existente = dao.buscar(indice);
        if (existente == null) {
            System.out.println("Cliente nao encontrado ou inativo.");
            return;
        }

        System.out.print("Novo nome (" + existente.getNome() + "): ");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Erro: o nome nao pode ser vazio.");
            return;
        }

        System.out.print("Novo CPF (" + existente.getCpf() + "): ");
        String cpf = scanner.nextLine().trim();
        String cpfDigitos = cpf.replaceAll("\\D", "");
        if (cpfDigitos.length() != 11) {
            System.out.println("Erro: o CPF deve conter exatamente 11 digitos.");
            return;
        }
        Cliente clienteMesmoCpf = dao.buscarPorCpf(cpf);
        if (clienteMesmoCpf != null && clienteMesmoCpf != existente) {
            System.out.println("Erro: ja existe outro cliente ativo com esse CPF.");
            return;
        }

        System.out.print("Novo e-mail (" + existente.getEmail() + "): ");
        String email = scanner.nextLine().trim();
        if (email.isEmpty() || !email.contains("@")) {
            System.out.println("Erro: informe um e-mail valido contendo @.");
            return;
        }

        System.out.print("Novo telefone (" + existente.getTelefone() + "): ");
        String telefone = scanner.nextLine().trim();
        if (telefone.isEmpty()) {
            System.out.println("Erro: o telefone nao pode ser vazio.");
            return;
        }

        Endereco endereco = lerEndereco(scanner);
        if (endereco == null) {
            return;
        }

        Cliente atualizado = new Cliente(nome, cpf, email, telefone, endereco,
                existente.getDataCriacao(), existente.getCriadoPor());
        dao.atualizar(indice, atualizado);
        System.out.println("Cliente atualizado com sucesso!");
    }

    private static void deletar(Scanner scanner, ClienteDao dao) {
        listar(dao);
        int indice = lerInteiro(scanner, "Informe o indice do cliente para deletar: ");
        if (dao.buscar(indice) == null) {
            System.out.println("Cliente nao encontrado ou ja inativo.");
            return;
        }
        dao.deletar(indice);
        System.out.println("Cliente removido (desativado) com sucesso!");
    }

    private static Endereco lerEndereco(Scanner scanner) {
        System.out.print("Rua: ");
        String rua = scanner.nextLine().trim();
        if (rua.isEmpty()) {
            System.out.println("Erro: a rua nao pode ser vazia.");
            return null;
        }

        int numero = lerInteiro(scanner, "Numero: ");
        if (numero <= 0) {
            System.out.println("Erro: o numero deve ser maior que zero.");
            return null;
        }

        System.out.print("Bairro: ");
        String bairro = scanner.nextLine().trim();
        if (bairro.isEmpty()) {
            System.out.println("Erro: o bairro nao pode ser vazio.");
            return null;
        }

        System.out.print("Cidade: ");
        String cidade = scanner.nextLine().trim();
        if (cidade.isEmpty()) {
            System.out.println("Erro: a cidade nao pode ser vazia.");
            return null;
        }

        return new Endereco(rua, numero, bairro, cidade);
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
}
