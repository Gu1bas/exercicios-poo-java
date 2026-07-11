package Ex3ComputadorEPerifericos.Dominio;

import java.util.ArrayList;
import java.util.List;

public class Computador {
    private String nomeDoDono;
    private List<Periferico> perifericos;

    public Computador(String nomeDoDono) {
        this.nomeDoDono = nomeDoDono;
        this.perifericos = new ArrayList<>();
    }

    public void conectarPeriferico(Periferico novoPeriferico) {
        this.perifericos.add(novoPeriferico);
    }

    public void mostrarSetup() {
        System.out.println("Nome do dono: " + this.nomeDoDono);
        if (this.perifericos.isEmpty()) return;
        for (Periferico periferico : this.perifericos) {
            System.out.println("- " + periferico.obterDescricao());
        }
    }
}
