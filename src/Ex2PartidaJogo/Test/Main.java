package Ex2PartidaJogo.Test;

import ExerciciosPOO.Ex2PartidaJogo.Dominio.Partida;

public class Main {
    public static void main(String[] args) {
        Partida partida = new Partida(1001, "Ranqueado");

        partida.adicionarEstatisticas("Nunu e Willump", 10, 16);
        partida.adicionarEstatisticas("Mordekaiser", 6, 6);
        partida.adicionarEstatisticas("Yasuo", 5, 5);
        partida.adicionarEstatisticas("Caitlyn", 10, 4);
        partida.adicionarEstatisticas("Leona", 3, 20);

        partida.imprimirPlacar();
    }
}
