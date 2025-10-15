package Aula13.Exercicios.ExercicioPilha;

import Aula13.Introdução.ListaLigada;

public class Main {
    public static void main(String[] args) {
        Aula13.Introdução.ListaLigada lista = new ListaLigada();
        lista.empilhar(90);
        lista.empilhar(80);
        lista.empilhar(70);
        lista.empilhar(60);
        lista.desempilhar();
        lista.espiar();
        lista.exibir();


    }
}
