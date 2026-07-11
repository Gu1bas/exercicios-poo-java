package ExArenaDeBatalha.Dominio;

public class Atirador extends Campeao implements AcaoCombate{
    public Atirador(String nome, int nivel) {
        super(nome, nivel);
    }

    @Override
    public void atacar() {
        System.out.println();
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println("Disparando rajada de flechas!");
    }

    @Override
    public void mostrarStatus() {
        System.out.println();
    }

}
