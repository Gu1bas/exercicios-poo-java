package Ex2PartidaJogo.Dominio;

public class EstatisticaJogador {
    private String personagem;
    private int abates;
    private int assistencia;

    public EstatisticaJogador(String personagem, int abates, int assistencia) {
        this.personagem = personagem;
        this.abates = abates;
        this.assistencia = assistencia;
    }

    public double calcularScore() {
        return (this.abates * 3) + assistencia;
    }

    public String obterDescricao() {
        return personagem + " | " + abates + " | " + assistencia + " | " + "Score Total: " + calcularScore();
    }
}
