package Aula13.Exercicios.ExercicioPilha;

public class No {
    public int elemento;
    public No proximo;

    public No(int elemento) {
        this.elemento = elemento;
        this.proximo = null;
    }

    @Override
    public String toString() {
        return "No{" +
                "elemento=" + elemento +
                ", proximo=" + proximo +
                '}';
    }
}
