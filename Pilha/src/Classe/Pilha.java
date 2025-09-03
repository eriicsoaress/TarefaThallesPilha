package Classe;

public class Pilha{
    private char[] elementos;
    private int topo;
    private int capacidade;

public Pilha(int capacidade){
    this.capacidade = capacidade;
    this.elementos = new char[capacidade];
    this.topo = -1;
    }

    public void empilhar(char elemento){
        if (estaCheia()) {
            System.out.println("Pilha cheia! Não e possivel empilhar.");
            return;
        }
        elementos[++topo] = elemento;
    }

    public char desempilhar(){
        if (estaVazia()) {
            System.out.println("Pilha vazia! Não e possivel desempilhar.");
            return '\0';
        }
        return elementos[topo--];
    }
    public boolean estaVazia(){
        return topo == -1;
    }
    public boolean estaCheia(){
        return topo == capacidade - 1;
    }

    public char topo(){
        if (estaVazia()) {
            return '\0';
        }
        return elementos[topo];
    }

    public int tamanho(){
        return topo + 1;
    }
}