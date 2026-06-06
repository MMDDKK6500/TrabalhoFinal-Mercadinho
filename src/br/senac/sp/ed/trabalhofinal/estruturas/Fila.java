package br.senac.sp.ed.trabalhofinal.estruturas;

// Fila, derivada da ListaDE
public class Fila<T> extends ListaDE<T> {
    
    // Método para ver o próximo da fila
    public T proximo() {
        return this.getInicio().getValor();
    }
    
    
    // Sobrescrever a inserção para inserir apenas no começo da fila
    @Override
    public void inserir(T valor) {
        if (this.pegarTamanho() == 0) {
            this.inserirPrimeiroElemento(valor);
            return;
        }     
        
        inserirInicioLista(valor);
    }
    
    // Método novo para remoção para poder ver o que foi removido
    public T remover() {
        No<T> aux = this.getFim();

        this.removerFimLista();
        
        return aux.getValor();
    }
    
}