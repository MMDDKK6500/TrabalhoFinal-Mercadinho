package br.senac.sp.ed.trabalhofinal;

import java.util.*;
import br.senac.sp.ed.trabalhofinal.estruturas.*;
/**
 * Classe principal do sistema - gerencia o mercadinho.
 *
 * ESTRUTURAS DE DADOS UTILIZADAS:
 * 1. ListaDE<Produto> - lista de todos os produtos no estoque
 * 2. HashMap<Integer, Produto> - busca rapida de produto por codigo
 * 3. Pilha<Venda> - historico de vendas (pilha: ultima venda no topo)
 * 4. Fila<String> - fila de clientes esperando atendimento
 */

public class Mercadinho {

    private String nome;
    // 1. ListaDE - armazena todos os produtos do estoque
    private ListaDE<Produto> estoque;
    // 2. HashMap - permite buscar produto pelo codigo rapidamente (sem percorrer a lista toda)
    private HashMap <Integer, Produto> tabelaProdutos;
    // 3. Pilha - historico de vendas; a ultima venda fica no topo
    private Pilha<Venda> historicoVendas;
    // 4. Fila - clientes em ordem de chegada (primeiro que entrou, primeiro atendido
    private Fila<String> filaClientes;

    private int proximoCodigo = 1; // controle automatico de codigo

    public Mercadinho(String nome) {
        this.nome = nome;
        this.estoque = new ListaDE<>();
        this.tabelaProdutos = new HashMap<>();
        this.historicoVendas = new Pilha();
        this.filaClientes = new Fila();
    }
    
    // ===================== CADASTRAR PRODUTO =====================
    public void cadastrarProduto(Scanner sc) {
        System.out.println("\n=== CADASTRAR PRODUTO ===");
        System.out.print("Nome do produto: ");
        String nome = sc.nextLine().trim();
        
        if (nome.isEmpty()) {
            System.out.println("[ERRO] Nome nao pode ser vazio!");
            return;
        }
        
        double preco = 0;
        
        try {
            System.out.print("Preco (ex: 3.50): ");
            preco = Double.parseDouble(sc.nextLine().replace(",", "."));
            if (preco < 0) throw new NumberFormatException();
            
        } catch (NumberFormatException e) {
            
            System.out.println("[ERRO] Preco invalido!");
            return;
        }
        
        int qtd = 0;
        
        try {
            System.out.print("Quantidade em estoque: ");
            qtd = Integer.parseInt(sc.nextLine());
            if (qtd < 0) throw new NumberFormatException();
            
        } catch (NumberFormatException e) {
            
            System.out.println("[ERRO] Quantidade invalida!");
            return;
        }
        Produto p = new Produto(proximoCodigo, nome, preco, qtd);
        
        // Adiciona na lista (ListaDE) e no mapa (HashMap)
        estoque.inserir(p);
        tabelaProdutos.put(proximoCodigo, p);
        proximoCodigo++;
        System.out.println("[OK] Produto cadastrado: " + p);
    }

    // ===================== LISTAR PRODUTOS =====================
    public void listarProdutos() {
        System.out.println("\n=== ESTOQUE ===");
        if (estoque.eVazia()) {
            System.out.println("Nenhum produto cadastrado.");
            return;
        }
        for (int i = 0; i < estoque.pegarTamanho(); i++) {
            System.out.println(estoque.pegar(i));
        }
    }

    // ===================== BUSCAR PRODUTO =====================
    public void buscarProduto(Scanner sc) {
        System.out.println("\n=== BUSCAR PRODUTO ===");
        System.out.print("Digite o codigo do produto: ");
        try {
            int cod = Integer.parseInt(sc.nextLine());
            
            // HashMap permite busca em tempo O(1) - muito rapido! :o
            Produto p = tabelaProdutos.get(cod);
            if (p == null) {
                System.out.println("[ERRO] Produto nao encontrado.");
            } else {
                System.out.println("Encontrado: " + p);
            }
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Codigo invalido!");
        }
    }

    // ===================== EDITAR PRODUTO =====================
    public void editarProduto(Scanner sc) {
        System.out.println("\n=== EDITAR PRODUTO ===");
        System.out.print("Codigo do produto a editar: ");
        try {
            
            int cod = Integer.parseInt(sc.nextLine());
            Produto p = tabelaProdutos.get(cod);
            if (p == null) {
                System.out.println("[ERRO] Produto nao encontrado.");
                return;
            }
            
            System.out.println("Produto atual: " + p);
            System.out.print("Novo nome (Enter para manter): ");
            
            String nome = sc.nextLine().trim();
            if (!nome.isEmpty()) p.setNome(nome);
            System.out.print("Novo preco (Enter para manter): ");
            
            String precoStr = sc.nextLine().trim();
            
            if (!precoStr.isEmpty()) {
                try {
                    double preco = Double.parseDouble(precoStr.replace(",", "."));
                    p.setPreco(preco);
                    
                } catch (NumberFormatException e) {
                    
                    System.out.println("[AVISO] Preco invalido, mantido o anterior.");
                }
            }
            System.out.print("Nova quantidade (Enter para manter): ");
            String qtdStr = sc.nextLine().trim();
            
            if (!qtdStr.isEmpty()) {
                try {
                    int qtd = Integer.parseInt(qtdStr);
                    p.setQuantidade(qtd);
                    
                } catch (NumberFormatException e) {
                    
                    System.out.println("[AVISO] Quantidade invalida, mantida a anterior.");
                }
            }
            System.out.println("[OK] Produto atualizado: " + p);
            
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Codigo invalido!");
        }
    }

    // ===================== REMOVER PRODUTO =====================
    public void removerProduto(Scanner sc) {
        System.out.println("\n=== REMOVER PRODUTO ===");
        System.out.print("Codigo do produto a remover: ");
        try {
            
            int cod = Integer.parseInt(sc.nextLine());
            Produto p = tabelaProdutos.get(cod);
            if (p == null) {
                System.out.println("[ERRO] Produto nao encontrado.");
                return;
            }
            
            estoque.remover(p); // remove da ListaDE
            tabelaProdutos.remove(cod); // remove do HashMap
            System.out.println("[OK] Produto removido: " + p.getNome());
            
        } catch (NumberFormatException e) {
            System.out.println("[ERRO] Codigo invalido!");
        }
    }

    // ===================== FILA DE CLIENTES =====================
    public void adicionarCliente(Scanner sc) {
        System.out.print("Nome do cliente: ");
        String nome = sc.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("[ERRO] Nome invalido!");
            return;
        }
        
        filaClientes.inserir(nome);
        System.out.println("[OK] " + nome + " adicionado(a) a fila. Fila atual: " + filaClientes);
    }
    
    public void atenderCliente(Scanner sc) {
        if (filaClientes.eVazia()) {
            System.out.println("Nenhum cliente na fila.");
            return;
        }
        String cliente = filaClientes.remover();
        System.out.println("[OK] Atendendo: " + cliente);
        
        System.out.println("\n=== REALIZAR VENDA ===");
        
        if (estoque.eVazia()) {
            System.out.println("[ERRO] Sem produtos no estoque!");
            System.out.println(cliente + " foi embora...");
            return;
        }
        
        Venda venda = new Venda(cliente);
        
        String continuar = "s";
        
        while (continuar.equalsIgnoreCase("s")) {
            
            listarProdutos();
            
            System.out.print("Codigo do produto: ");
            
            try {
                
                int cod = Integer.parseInt(sc.nextLine());
                
                Produto p = tabelaProdutos.get(cod);
                if (p == null) {
                    System.out.println("[ERRO] Produto nao encontrado.");
                    
                } else {
                    System.out.print("Quantidade: ");
                    int qtd = Integer.parseInt(sc.nextLine());
                    
                    if (qtd <= 0 || qtd > p.getQuantidade()) {
                        System.out.println("[ERRO] Quantidade invalida ou sem estoque suficiente");
                        
                    } else {
                        ItemVenda item = new ItemVenda(p.getCodigo(), p.getNome(), p.getPreco(), p.getQuantidade(), qtd);
                        venda.adicionarItem(item);
                        p.setQuantidade(p.getQuantidade() - qtd);
                        System.out.println("[OK] Item adicionado: " + item);
                    }
                }
            } catch (NumberFormatException e) {
                System.out.println("[ERRO] Valor invalido!");
            }
            
            System.out.print("Adicionar outro item? (s/n): ");
            continuar = sc.nextLine().trim();
        }
        
        if (!filaClientes.eVazia()) {
            System.out.println("Proximo na fila: " + filaClientes.proximo());
        } else {
            System.out.println("Fila vazia agora.");
        }
        
        if (venda.calcularTotalVenda() == 0) {
            System.out.println(cliente + " não comprou nada!");
        }
        
        // Empilha a venda no historico Pilha
        historicoVendas.inserir(venda);
        System.out.println(venda);
    }
    
    // ===================== HISTORICO DE VENDAS =====================
    public void verHistorico() {
        System.out.println("\n=== HISTORICO DE VENDAS ===");
        if (historicoVendas.eVazia()) {
            System.out.println("Nenhuma venda realizada ainda.");
            return;
        }
        
        // Cria um clone da pilha para poder percorrer ela completamente
        Pilha<Venda> copia = new Pilha<>();
        
        for (int i = 0; i < historicoVendas.pegarTamanho(); i++) {
            copia.inserir(historicoVendas.peek(i).getValor());
        }
        while (!copia.eVazia()) {
            System.out.println(copia.remover());
        }
    }
}