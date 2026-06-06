package br.senac.sp.ed.trabalhofinal;

/**
 * Classe que representa um Produto do estoque.
 * Aplica encapsulamento com atributos privados e metodos get/set.
 */

public class Produto {
    // Atributos privados - encapsulamento (OO)
    private int codigo;
    private String nome;
    private double preco;
    private int quantidade;
    
    // Construtor
    public Produto(int codigo, String nome, double preco, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
    
    // Getters
    public int getCodigo() {
        return codigo;
    }
    public String getNome() {
        return nome;
    }
    public double getPreco() {
        return preco;
    }
    public int getQuantidade() {
        return quantidade;
    }
    // Setters - permitem editar o produto
    public void setNome(String nome) {
        this.nome = nome;
    }
    public void setPreco(double preco) {
        this.preco = preco;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    
    // Exibe o produto formatado
    @Override
    public String toString() {
        return String.format("Cod: %d | %-20s | R$ %.2f | Qtd: %d",
            codigo, nome, preco, quantidade);
    }
}