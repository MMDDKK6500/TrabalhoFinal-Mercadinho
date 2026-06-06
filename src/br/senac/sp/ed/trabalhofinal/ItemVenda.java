package br.senac.sp.ed.trabalhofinal;

/**
 * Classe que representa um item vendido.
 * Herda de Produto - demonstrando HERANCA (OO).
 */

public class ItemVenda extends Produto {
    
    private int quantidadeVendida;
    
    // Construtor chama o construtor da classe pai (super)
    public ItemVenda(int codigo, String nome, double preco, int qtdEstoque, int quantidadeVen) {
        super(codigo, nome, preco, qtdEstoque);
        this.quantidadeVendida = quantidadeVen;
    }

    public int getQuantidadeVendida() {
        return quantidadeVendida;
    }
    
    // Calcula o total da venda desse item
    public double calcularTotal() {
        return getPreco() * quantidadeVendida;
    }
    
    // Polimorfismo - sobrescreve o toString da classe pai
    @Override
    public String toString() {
         return String.format("%s x%d = R$ %.2f", getNome(), quantidadeVendida, calcularTotal());
    }
}