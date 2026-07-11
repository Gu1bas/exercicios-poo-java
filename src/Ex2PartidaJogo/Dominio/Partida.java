package Ex2PartidaJogo.Dominio;

import java.util.ArrayList;
import java.util.List;

public class Partida {
    private int id;
    private String modoJogo;
    private List<EstatisticaJogador> estatisticas;

    public Partida(int id, String modoJogo) {
        this.id = id;
        this.modoJogo = modoJogo;
        this.estatisticas = new ArrayList<>();
    }

    public void adicionarEstatisticas(String personagem, int abates, int assistencia) {
        EstatisticaJogador estatisticaDoJogador = new EstatisticaJogador(personagem, abates, assistencia);
        this.estatisticas.add(estatisticaDoJogador);
    }

    public void imprimirPlacar() {
        System.out.println("ID da partida: " + this.id);
        System.out.println("Modo de Jogo: " + this.modoJogo);
        System.out.println("Estatisticas:");

        double scoreTime = 0;
        for (EstatisticaJogador estatisticaDoJogador : this.estatisticas) {
            System.out.println("- " + estatisticaDoJogador.obterDescricao());
            scoreTime += estatisticaDoJogador.calcularScore();
        }

        System.out.println("Score do Time: " + scoreTime);
    }
}
