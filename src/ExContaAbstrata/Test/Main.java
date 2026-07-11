package ExContaAbstrata.Test;

import ExerciciosPOO.ExContaAbstrata.Dominio.ContaCorrente;
import ExerciciosPOO.ExContaAbstrata.Dominio.ContaPoupanca;

public class Main {
    public static void main(String[] args) {
        ContaPoupanca poupanca = new ContaPoupanca("Guilherme");
        ContaCorrente corrente = new ContaCorrente("João");

        System.out.println("\n--- DEPOSITO ---");
        poupanca.depositar(500.0f);
        System.out.println("Saldo Atual Conta Poupança: R$" + poupanca.getSaldo());
        System.out.println();
        corrente.depositar(1000.0f);
        System.out.println("Saldo Atual Conta Corrente: R$" + corrente.getSaldo());

        System.out.println("\n--- SAQUE CONTA POUPANÇA ---");
        poupanca.sacar(500.0f);
        System.out.println("Saldo Atual Conta Poupança: R$" + poupanca.getSaldo());

        System.out.println("\n--- SAQUE CONTA CORRENTE ---");
        corrente.sacar(1000.0f);
        System.out.println("Saldo Atual Conta Corrente: R$" + corrente.getSaldo());

    }
}
