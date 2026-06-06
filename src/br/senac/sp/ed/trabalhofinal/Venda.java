package br.senac.sp.ed.trabalhofinal;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;


public class Venda {
    private String nomeCliente;
    private ArrayList <ItemVenda> itens; // ArrayList para guardar os itens da venda
    private String dataHora;
    
    public Venda(String nomeCliente) {
        this.nomeCliente = nomeCliente;
        this.itens = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        this.dataHora = LocalDateTime.now().format(fmt);
    }
    
    // Adiciona um item a venda
    public int adicionarItem(ItemVenda item) {
        itens.add(item);
        return 1;
    }
    
    // Calcula o total geral da venda
    public double calcularTotalVenda() {
        double total = 0;
        for (ItemVenda item: itens) {
            System.out.println(item);
            total += item.calcularTotal();
        }
        return total;
    }
    // Exibe o recibo da venda
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- VENDA ---\n");
        sb.append("Cliente : ").append(nomeCliente).append("\n");
        sb.append("Data/Hora: ").append(dataHora).append("\n");
        sb.append("Itens:\n");
        
        for (ItemVenda item: itens) {
            sb.append(" - ").append(item).append("\n");
        }
        
        sb.append(String.format("TOTAL: R$ %.2f\n", calcularTotalVenda()));
        sb.append("-------------");
        return sb.toString();
    }
}