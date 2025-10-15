package Aula13.Exercicios.ExercicioPilha;

import Aula13.Introdução.No;

public class ListaLigada {
    private No topo;


    public ListaLigada() {
        this.topo = null;

    }

    public  void empilhar(int elemento){
        No novoNo = new No(elemento);
        novoNo.proximo = topo;
        topo = novoNo;
        System.out.println("Empilhado: " + elemento);


    }


    public void desempilhar() {
       if(topo == null){
           System.out.println("Pilha esta vazia");
       }
        System.out.println("Desenpilhado: " + topo.elemento);
       topo = topo.proximo;



    }

    public void espiar() {
        if(topo == null){
            System.out.println("Pilha esta vazia");
            return;
        }
        System.out.println("Topo é : " + topo.elemento);

    }

    public void exibir() {
        if (topo == null) {
            System.out.println("A lista está vazia.");
            return;
        }
        No atual = topo;
        while (atual != null) {
            System.out.print(atual.elemento + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }

}

