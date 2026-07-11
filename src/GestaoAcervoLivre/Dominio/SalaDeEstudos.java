package GestaoAcervoLivre.Dominio;

public class SalaDeEstudos implements Emprestavel{
    boolean emprestado = false;

    @Override
    public void emprestar() {
        emprestado = true;
        System.out.println("\nSala de estudos reservada por 2 horas.");
    }

    @Override
    public void devolver() {
        emprestado = false;
    }

    @Override
    public void verificarDisponibilidade() {
         if (emprestado == true) {
             System.out.println("Sala de Estudo Já Reservada.");
         } else {
             System.out.println("Sala de Estudo Disponível.");
         }
    }
}
