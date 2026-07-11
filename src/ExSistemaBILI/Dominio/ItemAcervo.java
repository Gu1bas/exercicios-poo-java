package ExSistemaBILI.Dominio;

public class ItemAcervo implements  Emprestavel {
    private String titulo;
    private int codigoID;

    public ItemAcervo(String titulo, int codigoID) {
        this.titulo = titulo;
        this.codigoID = codigoID;
    }

    public void exibirDetalhes() {
        System.out.println("Título: " + titulo + "\nCódigo ID: " + codigoID);
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return 0.0;
    }
}
