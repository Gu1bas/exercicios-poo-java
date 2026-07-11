package SistemaDeMontagemDePC.Dominio;

public class PlacaDeVideo extends PecaHardware{
    private int memoriaVRAM;

    public PlacaDeVideo(String marca, String modelo, double precoBase, int memoriaVRAM) {
        super(marca, modelo, precoBase);
        this.memoriaVRAM = memoriaVRAM;
    }

    @Override
    public void exibirEspecificadores(){
        super.exibirEspecificadores();
        System.out.println("Memória: " + this.memoriaVRAM + " VRAM");
    }

    @Override
    public double calcularPrecoFinal(){
        return super.calcularPrecoFinal() * 1.10;
    }

    public void fazerOverClock() {
        System.out.println("Overclock padrão ativado. Frequência base aumentada em 100MHz");
    }

    public void fazerOverClock(int mhzGanhos) {
        System.out.println("Overclock customizado ativado. Frequência aumentada em " + mhzGanhos + "MHz.");
    }
}
