package SistemaDeMontagemDePC.Dominio;

public class PecaHardware implements Componente{
    private String marca;
    private String modelo;
    private double precoBase;

    public PecaHardware(String marca, String modelo, double precoBase) {
        this.marca = marca;
        this.modelo = modelo;
        this.precoBase = precoBase;
    }

    public void exibirEspecificadores() {
        System.out.println("Marca: " + this.marca + "\nModelo: " + this.modelo + "\nPreço Base: " + this.precoBase);
    }

    @Override
    public double calcularPrecoFinal() {
        return this.precoBase;
    }

}
