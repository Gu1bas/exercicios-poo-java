package ExSistemaBILI.Test;

import ExerciciosPOO.ExSistemaBILI.Dominio.GerenciadorBILI;
import ExerciciosPOO.ExSistemaBILI.Dominio.LivroFisico;
import ExerciciosPOO.ExSistemaBILI.Dominio.MidiaDigital;

public class Main {
    public static void main(String[] args) {
        LivroFisico livroFisico = new LivroFisico("HP", 111, "J.K");
        LivroFisico livroFisico2 = new LivroFisico("Cu", 112, "XOTA");
        MidiaDigital midiaDigital = new MidiaDigital("GOT",222, 100);

        livroFisico.registrarLeitura();
        livroFisico.registrarLeitura(10);

        GerenciadorBILI gerenciador = new GerenciadorBILI();

        gerenciador.adicionarItem(livroFisico);
        gerenciador.adicionarItem(livroFisico2);
        gerenciador.adicionarItem(midiaDigital);
        gerenciador.processarMultas(5);
    }
}
