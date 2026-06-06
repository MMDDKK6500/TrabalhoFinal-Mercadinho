package br.senac.sp.ed.trabalhofinal.estruturas;


// Lista Duplamente Encadeada
// Métodos que normalmente ficariam privadas foram colocadas como protected
// Para as subclasses(Fila e Pilha) poderem sobrescever esses métodos.
public class ListaDE<T> {
    
    // Encapsulamento em private
    private No<T> inicio;
    private No<T> fim;

    public ListaDE() {
        this.inicio = null;
        this.fim = null;
    }
    
    public No<T> getInicio() {
        return inicio;
    }

    protected void setInicio(No<T> inicio) {
        this.inicio = inicio;
    }
    
    public No<T> getFim() {
        return fim;
    }
    
    protected void setFim(No<T> fim) {
        this.fim = fim;
    }
    
    public T pegar(int index) {
        No<T> temp;
        
        if (index < Math.floor(pegarTamanho() / 2)) {
            temp = this.getInicio();
            
            for (int i = 0; i < index; i++) {
                temp = temp.getDireita();
            }
            
            return temp.getValor();
            
        } else {
            
            temp = this.getFim();
            
            for (int i = pegarTamanho() - 1; i > index; i--) {
                temp = temp.getEsquerda();
            }
            
            return temp.getValor();
        }
    }
    
    protected void inserirPrimeiroElemento(T valor) {
        No<T> primeiro = new No(valor);
        
        this.setInicio(primeiro);
        this.setFim(primeiro);
    }
    
    protected void inserirInicioLista(T valor) {
        No<T> aux = new No(valor);
        
        aux.setDireita(this.getInicio());
        
        this.getInicio().setEsquerda(aux);
        this.setInicio(aux);
    }
    
    protected void inserirFimLista(T valor) {
        No<T> aux = new No(valor);
        
        aux.setEsquerda(this.getFim());
        
        this.getFim().setDireita(aux);
        this.setFim(aux);
        
    }
    
    protected void inserirMeioLista(T valor, int pos) {
        if (pos <= 0) {
            this.inserirInicioLista(valor);
            return;
        } else if (pos >= this.pegarTamanho()) {
            this.inserirFimLista(valor);
            return;
        }
        
        No<T> aux = new No(valor);
        No<T> temp = this.getInicio();
        
        for (int i = 0; i < pos - 1; i++) {
            temp = temp.getDireita();
        }
        
        No proximo = temp.getDireita();
        
        aux.setEsquerda(temp);
        aux.setDireita(proximo);
        
        temp.setDireita(aux);
        proximo.setEsquerda(aux);
    }
    
    public void inserir(T valor) {
        if (this.pegarTamanho() == 0) {
            inserirPrimeiroElemento(valor);
            return;
        }
        
        inserirFimLista(valor);
        
    }
    
    public void inserir(T valor, int pos) {
        if (this.pegarTamanho() == 0) {
            inserirPrimeiroElemento(valor);
            return;
        }
        
        if (pos > this.pegarTamanho()) {
            System.out.println("Erro: Posição inválida na lista!");
            return;
        }
        
        inserirMeioLista(valor, pos);
    }
    
    
    // Remoções
    protected void removerPrimeiroLista() {    
        if (this.getInicio() == null) return;

        if (this.getInicio() == this.getFim()) {
            this.setInicio(null);
            this.setFim(null);
        } else { // Se tem mais de 1
            this.setInicio(this.getInicio().getDireita());
            this.getInicio().setEsquerda(null); 
        }
    }
    
    protected void removerFimLista() {
        if (this.getFim() == null) return;

        if (this.getInicio() == this.getFim()) {
            this.setInicio(null);
            this.setFim(null);
        } else { // Se tem mais de 1
            No anterior = this.getFim().getEsquerda();
            anterior.setDireita(null);
            this.setFim(anterior);
        }
    }
    
    protected void removerMeioLista(int pos) {
//        int tamanho = this.pegarTamanho();
        
        No atual = this.getInicio();
        for (int i = 0; i < pos; i++) {
            atual = atual.getDireita();
        }

        No anterior = atual.getEsquerda();
        No proximo = atual.getDireita();
        
        anterior.setDireita(proximo);
        proximo.setEsquerda(anterior);

        atual.setEsquerda(null);
        atual.setDireita(null);
    }
    
    public void remover(int pos) {
        int tamanho = this.pegarTamanho();
        
        if (pos < 0 || pos >= tamanho) {
            System.out.println("Erro: Posição inválida na lista!");
            return;
        }

        if (pos == 0) {
            this.removerPrimeiroLista();
            return;
        }

        if (pos == tamanho - 1) {
            this.removerFimLista();
            return;
        }
        
        this.removerMeioLista(pos);

    }
    
    public void remover(T valor) {
        No<T> temp = this.getInicio();
        int index = 0;
        
        while(temp.getValor() != valor || temp.getValor() != null) {
            temp.getDireita();
            index++;
        }
        
        if (temp == null) {
            throw new IllegalArgumentException("Objeto não encontrado");
        }        
        
        removerMeioLista(index);
    }
    
    public int pegarTamanho() {
        if (this.getInicio() == null) return 0;
        No aux = this.getInicio().getDireita();
        int qtd = 1;
        
        while (aux != null) {
            aux = aux.getDireita();
            qtd++;
        }
        
        return qtd;
    }
    
    public boolean eVazia() {
        return pegarTamanho() == 0;
    }

    @Override
    public String toString() {
        No temp = this.inicio;
        
        String dados = "";
        
        if (temp == null) {
            dados = "Lista Vazia.";
            return dados;
        }
        
        dados += temp.getValor() + " - ";
        
        temp = temp.getDireita();
        
        while (temp != null) {
            dados += temp.getValor() + " - ";
            temp = temp.getDireita();
        }
        
        return dados;
    }
    
}