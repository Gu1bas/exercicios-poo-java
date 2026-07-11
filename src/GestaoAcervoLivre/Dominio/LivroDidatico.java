package GestaoAcervoLivre.Dominio;

public class LivroDidatico extends ItemAcervo implements Emprestavel{
    public LivroDidatico(String titulo, String autor) {
        super(titulo, autor);
    }

    boolean emprestado = false;

    @Override
    public void emprestar() {
        emprestado = true;
        System.out.println("Prazo de Devolução: 7 dias");
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public void verificarDisponibilidade() {
        if (emprestado == true) {
            System.out.println("Livro Já Emprestado");
        } else {
            System.out.println("Livro Disponível");
        }
    }
}
