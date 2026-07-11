package ExArenaDeBatalha.Dominio;

public class MotorDoJogo {
    public void simularTurno(AcaoCombate entidade) {
        entidade.usarHabilidadeEspecial();
        entidade.mostrarStatus();
    }
}
