package ExArenaDeBatalha.Dominio;

public class TanqueMagico extends Campeao implements AcaoCombate{
    public TanqueMagico(String nome, int nivel) {
        super(nome, nivel);
    }

    @Override
    public void atacar() {
        System.out.println();
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println("Rolando uma bola de neve gigante!");
    }

    @Override
    public void mostrarStatus() {
        System.out.println();
    }
}
