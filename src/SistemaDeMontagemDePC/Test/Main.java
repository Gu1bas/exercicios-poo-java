package SistemaDeMontagemDePC.Test;

import ExerciciosPOO.SistemaDeMontagemDePC.Dominio.Gabinete;
import ExerciciosPOO.SistemaDeMontagemDePC.Dominio.PlacaDeVideo;
import ExerciciosPOO.SistemaDeMontagemDePC.Dominio.Processador;

public class Main {
    public static void main(String[] args) {
        Processador processador = new Processador("Ryzen", "AMD", 600, 3.6);
        PlacaDeVideo placaDeVideo = new PlacaDeVideo("Nvidia", "RTX", 1929.99, 8);

        placaDeVideo.fazerOverClock();
        placaDeVideo.fazerOverClock(200);

        Gabinete gabinete = new Gabinete();

        gabinete.instalarPeca(processador);
        gabinete.instalarPeca(placaDeVideo);

        System.out.println("\nValor Total do PC: " + gabinete.calcularValorTotalPC());
    }
}
