package GestaoAcervoLivre.Dominio;

public class SistemaBiblioteca {
    public void processarReserva(Emprestavel item) {
        item.emprestar();
        item.verificarDisponibilidade();
    }
}
