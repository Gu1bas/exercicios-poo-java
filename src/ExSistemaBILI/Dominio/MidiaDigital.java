package ExSistemaBILI.Dominio;

public class MidiaDigital extends ItemAcervo{
    private double tamanhoMB;

    public MidiaDigital(String titulo, int codigoID, double tamanhoMB) {
        super(titulo, codigoID);
        this.tamanhoMB = tamanhoMB;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("\nMídia Digital:");
        super.exibirDetalhes();
        System.out.println("Tamanho (MB): " + tamanhoMB);
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0.0;
    }
}
