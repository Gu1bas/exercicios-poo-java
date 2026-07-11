package GestaoAcervoLivre.Test;

import ExerciciosPOO.GestaoAcervoLivre.Dominio.*;

public class Main {
    public static void main(String[] args) {
        SistemaBiblioteca sistemaBiblioteca = new SistemaBiblioteca();

        LivroDidatico livroDidatico = new LivroDidatico("Robótica", "John Smith");
        RevistaCientifica revistaCientifica = new RevistaCientifica("Astronomia", "Albert Einstein");
        SalaDeEstudos salaDeEstudos = new SalaDeEstudos();

        Emprestavel[] emprestavels = {livroDidatico, revistaCientifica, salaDeEstudos};

        for (Emprestavel emprestavel : emprestavels) {
            sistemaBiblioteca.processarReserva(emprestavel);
        }
    }
}
