package SistemaDeMontagemDePC.Dominio;

public class Processador extends PecaHardware{
    private double frequenciaGhz;

    public Processador(String marca, String modelo, double precoBase, double frequenciaGhz) {
        super(marca, modelo, precoBase);
        this.frequenciaGhz = frequenciaGhz;
    }

    @Override
    public void exibirEspecificadores() {
        super.exibirEspecificadores();
        System.out.println("Frequência: " + this.frequenciaGhz + " Ghz.");
    }

    @Override
    public double calcularPrecoFinal() {
        return super.calcularPrecoFinal() * 1.05;
    }


}
