package ExArenaDeBatalha.Test;

import ExerciciosPOO.ExArenaDeBatalha.Dominio.*;

public class Main {
    public static void main(String[] args) {
        Atirador atirador = new Atirador("Ashe", 18);
        TanqueMagico tanque = new TanqueMagico("Willump", 18);
        TorreDeDefesa torre = new TorreDeDefesa();

        AcaoCombate[] personagens = {atirador, tanque, torre};

        MotorDoJogo motorDoJogo = new MotorDoJogo();

        for (AcaoCombate personagem : personagens) {
            motorDoJogo.simularTurno(personagem);
        }
    }
}
