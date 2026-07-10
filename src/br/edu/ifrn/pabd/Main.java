package br.edu.ifrn.pabd;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static ArrayList<Produto> estoque = new ArrayList<>();
    private static int proximoId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;

        do {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            while (!scanner.hasNextInt()) {
                System.out.println("\n[Erro] Digite apenas números!");
                exibirMenu();
                System.out.print("Escolha uma opção: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpar o buffer

            switch (opcao) {
                case 1: cadastrarProduto(); break;
                case 2: listarProdutos(); break;
                case 3: registrarEntrada(); break;
                case 4: registrarSaida(); break;
                case 0: System.out.println("\nSaindo do sistema... Até logo!"); break;
                default: System.out.println("\n[Erro] Opção inválida! Tente novamente.");
            }
            if (opcao != 0) {
                System.out.println("\nPressione Enter para continuar...");
                scanner.nextLine();
            }

        } while (opcao != 0);
        
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n==================================================");
        System.out.println("           SISTEMA DE CONTROLE DE ESTOQUE         ");
        System.out.println("==================================================");
        System.out.println("[ 1 ] Cadastrar Novo Produto");
        System.out.println("[ 2 ] Listar Produtos em Estoque");
        System.out.println("[ 3 ] Registrar Entrada de Mercadoria");
        System.out.println("[ 4 ] Registrar Saída de Mercadoria");
        System.out.println("[ 0 ] Sair do Sistema");
        System.out.println("==================================================");
    }

    private static void cadastrarProduto() {
        System.out.println("\n--- Cadastrar Novo Produto ---");
        System.out.print("Nome do produto: ");
        String nome = scanner.nextLine();
        System.out.print("Quantidade inicial: ");
        int qtd = scanner.nextInt();
        System.out.print("Preço unitário: R$ ");
        double preco = scanner.nextDouble();

        Produto p = new Produto(proximoId++, nome, qtd, preco);
        estoque.add(p);
        System.out.println("\n[Sucesso] Produto cadastrado com sucesso!");
    }

    private static void listarProdutos() {
        System.out.println("\n--- Produtos em Estoque ---");
        if (estoque.isEmpty()) {
            System.out.println("O estoque está vazio.");
            return;
        }
        for (Produto p : estoque) {
            System.out.println(p);
        }
    }

    private static void registrarEntrada() {
        System.out.println("\n--- Registrar Entrada de Mercadoria ---");
        Produto p = buscarProdutoPorId();
        if (p != null) {
            System.out.print("Quantidade a adicionar: ");
            int qtd = scanner.nextInt();
            p.adicionarEstoque(qtd);
            System.out.println("\n[Sucesso] Estoque atualizado!");
        }
    }

    private static void registrarSaida() {
        System.out.println("\n--- Registrar Saída de Mercadoria ---");
        Produto p = buscarProdutoPorId();
        if (p != null) {
            System.out.print("Quantidade a retirar: ");
            int qtd = scanner.nextInt();
            if (qtd <= p.getQuantidade()) {
                p.removerEstoque(qtd);
                System.out.println("\n[Sucesso] Saída registrada!");
            } else {
                System.out.println("\n[Erro] Quantidade insuficiente em estoque!");
            }
        }
    }

    private static Produto buscarProdutoPorId() {
        System.out.print("Digite o ID do produto: ");
        int id = scanner.nextInt();
        for (Produto p : estoque) {
            if (p.getId() == id) {
                return p;
            }
        }
        System.out.println("\n[Erro] Produto não encontrado!");
        return null;
    }
}