package GestaoAcervoLivre.Dominio;

public class RevistaCientifica extends ItemAcervo implements Emprestavel{
    public RevistaCientifica(String titulo, String autor){
        super(titulo, autor);
    }

    boolean emprestado = false;

    @Override
    public void emprestar() {
        emprestado = true;
        System.out.println("\nPrazo de Devolução: 2 dias");
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public void verificarDisponibilidade() {
        if (emprestado == true) {
            System.out.println("Revista Já Emprestada");
        } else {
            System.out.println("Revista Disponível");
        }
    }
}
