package Aula13.Exercicios.ExercicioFila;

import Aula13.Introdução.No;

public class ListaLigada {
    private No inicio;
    private No fim;


    public ListaLigada() {
        this.inicio = null;
        this.fim = null;

    }

    public void enfileirar(int elemento) {
        No novoNo = new No(elemento);

        if (inicio == null) {
            inicio = novoNo;
            fim = novoNo;
        } else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        System.out.println("Enfileirado: " + elemento);

    }


    public void desenfileirar() {
        if (inicio == null) {
            System.out.println("Fila esta vazia");
            return;
        }
        int removido = inicio.elemento;
        inicio = inicio.proximo;
        if (inicio == null) {
            fim = null;
        }
        System.out.println("Desenfileirado: " + removido);
    }


    public void espiar() {
        if (inicio == null) {
            System.out.println("Fila esta vazia");
            return;
        }
        System.out.println("Primeiro da fila  é : " + inicio.elemento);

    }


    public void exibir() {
        if (inicio == null) {
            System.out.println("A lista está vazia.");
            return;
        }
        No atual = inicio;
        System.out.println("Elementos da Fila:");
        while (atual != null) {
            System.out.print(atual.elemento + " ");
            atual = atual.proximo;
        }
        System.out.println();
    }
}



