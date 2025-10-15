package Aula13.Exercicios.Exercicio3;

public class Main {
    public static void main(String[] args) {
        ListaLigada lista = new ListaLigada();
        lista.adicionarInicio(20);
        lista.adicionarInicio(10);
        lista.adicionarFinal(40);
        lista.adicionarNaPosicao(35,0);
        lista.removerPorValor(10);
    }
}
