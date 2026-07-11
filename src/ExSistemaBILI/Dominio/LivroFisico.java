package ExSistemaBILI.Dominio;

public class LivroFisico extends ItemAcervo{
    private String autor;

    public LivroFisico(String titulo, int codigoID, String autor) {
        super(titulo, codigoID);
        this.autor = autor;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("\nLivro Físico:");
        super.exibirDetalhes();
        System.out.println("Autor: " + autor);
    }

    @Override
    public double calcularMulta(int diasAtraso) {
        return diasAtraso * 2.00;
    }

    public void registrarLeitura() {
        System.out.println("Leitura do livro iniciada do começo.");
    }
    public void registrarLeitura(int paginaAtual) {
        System.out.println("Leitura continuada a partir da página " + paginaAtual);
    }
}
