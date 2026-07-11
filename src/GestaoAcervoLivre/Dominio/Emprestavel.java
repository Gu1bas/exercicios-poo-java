package GestaoAcervoLivre.Dominio;

public interface Emprestavel {
    void emprestar();
    void devolver();
    void verificarDisponibilidade();
}
