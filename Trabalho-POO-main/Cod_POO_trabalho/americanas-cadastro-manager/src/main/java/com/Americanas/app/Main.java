package app;

import model.Cliente;
import model.Produto;
import model.Pedido;
import util.validacoes;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static List<Cliente> clientes = new ArrayList<>();
    private static List<Produto> produtos = new ArrayList<>();
    private static List<Pedido> pedidos = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            System.out.println("\n===== AMERICANAS CADASTRO MANAGER =====");
            System.out.println("1 - Cadastrar Cliente");
            System.out.println("2 - Listar Clientes");
            System.out.println("3 - Remover Cliente");
            System.out.println("4 - Cadastrar Produto");
            System.out.println("5 - Listar Produtos");
            System.out.println("6 - Criar Pedido");
            System.out.println("7 - Listar Pedidos");
            System.out.println("0 - Sair");
            opcao = validacoes.validarInteiro(scanner, "Escolha uma opção: ", 0, 7);

            switch (opcao) {
                case 1 -> cadastrarCliente();
                case 2 -> listarClientes();
                case 3 -> removerCliente();
                case 4 -> cadastrarProduto();
                case 5 -> listarProdutos();
                case 6 -> criarPedido();
                case 7 -> listarPedidos();
                case 0 -> System.out.println("Saindo... Obrigado por usar o sistema!");
            }
        } while (opcao != 0);
    }

    private static void cadastrarCliente() {
        String nome = validacoes.validarString(scanner, "Nome: ");
        String cpf;
        do {
            cpf = validacoes.validarString(scanner, "CPF (11 dígitos): ");
        } while (!validacoes.validarCPF(cpf));
        String email;
        do {
            email = validacoes.validarString(scanner, "E-mail: ");
        } while (!validacoes.validarEmail(email));

        Cliente cliente = new Cliente(nome, cpf, email);
        clientes.add(cliente);
        System.out.println("Cliente cadastrado com sucesso!");
    }

    private static void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado.");
        } else {
            for (int i = 0; i < clientes.size(); i++) {
                System.out.println(i + " - " + clientes.get(i));
            }
        }
    }

    private static void removerCliente() {
        listarClientes();
        if (!clientes.isEmpty()) {
            int indice = validacoes.validarInteiro(scanner, "Informe o índice do cliente para remover: ", 0, clientes.size() - 1);
            clientes.remove(indice);
            System.out.println("Cliente removido com sucesso!");
        }
    }

    private static void cadastrarProduto() {
        String nome = validacoes.validarString(scanner, "Nome do produto: ");
        double preco = validacoes.validarDouble(scanner, "Preço do produto: ", 0);
        int estoque = validacoes.validarInteiro(scanner, "Estoque inicial: ", 0, 1000);

        Produto produto = new Produto(nome, preco, estoque);
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");
    }

    private static void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado.");
        } else {
            for (int i = 0; i < produtos.size(); i++) {
                System.out.println(i + " - " + produtos.get(i));
            }
        }
    }

    private static void criarPedido() {
        listarClientes();
        if (clientes.isEmpty() || produtos.isEmpty()) {
            System.out.println("⚠ Não é possível criar pedidos sem clientes e produtos.");
            return;
        }

        int indiceCliente = validacoes.validarInteiro(scanner, "Escolha o índice do cliente: ", 0, clientes.size() - 1);
        Pedido pedido = new Pedido(clientes.get(indiceCliente));

        String continuar;
        do {
            listarProdutos();
            int indiceProduto = validacoes.validarInteiro(scanner, "Escolha o índice do produto: ", 0, produtos.size() - 1);
            pedido.adicionarProduto(produtos.get(indiceProduto));
            System.out.print("Adicionar outro produto? (s/n): ");
            continuar = scanner.nextLine().toLowerCase();
        } while (continuar.equals("s"));

        pedidos.add(pedido);
        System.out.println("Pedido criado com sucesso!");
    }

    private static void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("Nenhum pedido realizado.");
        } else {
            for (Pedido pedido : pedidos) {
                System.out.println(pedido);
            }
        }
    }
}
