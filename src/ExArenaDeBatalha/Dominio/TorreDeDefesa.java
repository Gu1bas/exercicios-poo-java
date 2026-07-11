package ExArenaDeBatalha.Dominio;

public class TorreDeDefesa implements AcaoCombate{
    @Override
    public void atacar() {
        System.out.println();
    }

    @Override
    public void usarHabilidadeEspecial() {
        System.out.println("A torre está focando o inimigo mais próximo!");
    }

    @Override
    public void mostrarStatus() {
        System.out.println();
    }

}
