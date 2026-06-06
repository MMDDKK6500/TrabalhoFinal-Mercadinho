package br.senac.sp.ed.trabalhofinal.estruturas;

// Pilha, derivada da ListaDE
public class Pilha<T> extends ListaDE<T> {
    
    
    public T peek() {
        return this.getInicio().getValor();
    }
    
    public No<T> peek(int index) {
        No temp = this.getInicio();
        
        for (int i = 0; i < index; i++) {
            temp = temp.getDireita();
        }
        
        return temp;
    }
    
    @Override
    public void inserir(T valor) {
        if (this.pegarTamanho() == 0) {
            inserirPrimeiroElemento(valor);
            return;
        }     
        
        inserirInicioLista(valor);      
    }
    
    // Remoção
    public T remover() {
        No<T> aux = this.getInicio();

        removerPrimeiroLista();
        
        return aux.getValor();
    }
    
}