package Aula13.Exercicios.Exercicio3;

import Aula13.Introdução.No;

public class ListaLigada<T> {
    Node<T> inicio;
    int tamanho;

    public void adicionarInicio(T elemento) {
        Node novoNo = new Node(elemento);
        if (inicio == null) {
            inicio = novoNo;

        } else {
            inicio.proximo = inicio;
            inicio = novoNo;

        }
        tamanho++;
        System.out.println("Adicionado novo elemento: " + elemento);
    }

    public void adicionarFinal(T elemento) {
        Node novoNo = new Node(elemento);
        if (inicio == null) {
            inicio = novoNo;
        }
        else {
            Node<T> atual = inicio;

            while (atual.proximo != null) {
                atual = atual.proximo;
            }
            atual.proximo = novoNo;
        }
        tamanho++;
        System.out.println("Adicionado novo elemento no final: " + elemento);
    }

    public void adicionarNaPosicao(T elemento, int posicao) {
       if(posicao > 0 || posicao < tamanho){

        Node novoNo = new Node(elemento);
        if (posicao == 0) {
            novoNo.proximo = inicio;
            inicio = novoNo;
        }
        else{
            Node<T> atual = inicio;
            Node<T> anterior = null;
            int contador = 0;

            while (contador <  posicao) {
                anterior = atual;
                atual = atual.proximo;
                contador++;

            }
            novoNo.proximo = atual;
            anterior.proximo = novoNo;





        }
        tamanho++;

        System.out.println("Adicionado novo elemento: " + elemento + ", Na posicao: " + posicao);
    }}

    public T removerPorValor(T elemento) {
      if (inicio == null) {
          System.out.println("Lista vazia");
          return null;
      }
      if(inicio.valor.equals(elemento)){
          T removido = inicio.valor;
          inicio = inicio.proximo;
          tamanho--;
          System.out.println("Removido elemento: " + elemento);
          return removido;
      }
       Node<T> atual = inicio;
      Node<T> anterior = null;
      while (atual != null && !atual.valor.equals(elemento)) {
          anterior = atual;
          atual = atual.proximo;
      }
      if (atual == null) {
          System.out.println("Elemento nao encontrado");
          return null;
      }
      anterior.proximo = atual.proximo;
      tamanho--;
      System.out.println("Removido elemento: " + elemento);
      return elemento;

    }

    public void buscarPosicao(int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            System.out.println("Posicao invalida");
            return;
        }

        Node<T> atual = inicio;
        int contador = 0;

        while (contador < posicao) {
            atual = atual.proximo;
            contador++;

        }
        System.out.println("Valor: "+atual.valor + " Na posicao: " + posicao);


    }
    public void AtualizarPosicao(T elemento, int posicao) {
        if (posicao < 0 || posicao >= tamanho) {
            System.out.println("Posicao invalida");
            return;
        }

        Node<T> atual = inicio;
        int contador = 0;

        while (contador < posicao) {
            atual = atual.proximo;
            contador++;

        }
        atual.valor = elemento;
        System.out.println("ValorAtualizado: "+atual.valor + " Na posicao: " + posicao);


    }

    public int tamanho() {
        return tamanho;
    }

    public boolean estaVazia(){
        return inicio == null;

    }

    public void limpar() {
        inicio = null;
        tamanho = 0;
        System.out.println("Lista limpa com sucesso");
    }
    public void exibir() {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }
        Node<T> atual = inicio;
        System.out.println("Elementos da Lista:");
        while (atual != null) {
            System.out.print(atual.valor + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }


}




