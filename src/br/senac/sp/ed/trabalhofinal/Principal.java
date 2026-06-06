package br.senac.sp.ed.trabalhofinal;

import java.util.Scanner;

/**
 * Classe principal - inicia o simulação de mercadinho
 */

public class Principal {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        Mercadinho mercadinho = new Mercadinho("Mercadinho do João");
        
        System.out.println("===========================================");
        System.out.println(" BEM-VINDO AO MERCADINHO DO JOÃO! ");
        System.out.println("===========================================");
        
        int opcao = -1;
        
        while (opcao != 0) {
            
            System.out.println("\n===== MENU PRINCIPAL =====");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Buscar produto por codigo");
            System.out.println("4 - Editar produto");
            System.out.println("5 - Remover produto");
            System.out.println("6 - Adicionar cliente na fila");
            System.out.println("7 - Atender proximo cliente");
            System.out.println("8 - Ver historico de vendas");
            System.out.println("9 - Sair");
            System.out.print("Escolha: ");
            
            try {
                
                opcao = Integer.parseInt(scanner.nextLine());
                
            } catch (NumberFormatException e) {
                
                System.out.println("[ERRO] Digite um numero valido!");
                continue;
                
            }
            
            switch (opcao) {
                case 1 -> mercadinho.cadastrarProduto(scanner);
                case 2 -> mercadinho.listarProdutos();
                case 3 -> mercadinho.buscarProduto(scanner);
                case 4 -> mercadinho.editarProduto(scanner);
                case 5 -> mercadinho.removerProduto(scanner);
                case 6 -> mercadinho.adicionarCliente(scanner);
                case 7 -> mercadinho.atenderCliente(scanner);
                case 8 -> mercadinho.verHistorico();
                case 9 -> {
                    System.out.println("Encerrando o sistema. Ate logo!");
                    System.exit(0);
                }
                default -> System.out.println("[ERRO] Opcao invalida!");
            }
        }
        scanner.close();
    }
}