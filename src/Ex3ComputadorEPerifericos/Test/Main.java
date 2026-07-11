package Ex3ComputadorEPerifericos.Test;

import ExerciciosPOO.Ex3ComputadorEPerifericos.Dominio.Computador;
import ExerciciosPOO.Ex3ComputadorEPerifericos.Dominio.Periferico;

public class Main {
    public static void main(String[] args) {
        Periferico periferico1 = new Periferico("Mouse Sem Fio", "Attack Shark X11", 75.00);
        Periferico periferico2 = new Periferico("Teclado Mecânico", "Superframe", 100.00);
        Computador computador = new Computador("Guilherme");

        computador.conectarPeriferico(periferico1);
        computador.conectarPeriferico(periferico2);

//        computador.mostrarSetup();

//        computador = null;

        computador.mostrarSetup();

        System.out.println("\nO PC foi pro espaço, mas o periférico sobreviveu: " + periferico1.obterDescricao());
    }
}
