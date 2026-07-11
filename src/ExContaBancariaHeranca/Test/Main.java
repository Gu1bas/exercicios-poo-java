package ExContaBancariaHeranca.Test;

import ExerciciosPOO.ExContaBancariaHeranca.Dominio.ContaCorrente;
import ExerciciosPOO.ExContaBancariaHeranca.Dominio.ContaPoupanca;
import ExerciciosPOO.ExContaBancariaHeranca.Dominio.TransferenciaBancaria;

public class Main {
    public static void main(String[] args) {
        System.out.println("--- CRIANDO AS CONTAS ---");
        ContaPoupanca poupanca = new ContaPoupanca();
        ContaCorrente corrente = new ContaCorrente();

        poupanca.depositar(100.0);
        corrente.depositar(200.0);

        System.out.println("\nSaldo Poupança inicial: R$" + poupanca.getSaldo());
        System.out.println("\nSaldo Corrente inicial: R$" + corrente.getSaldo());

        System.out.println("\n--- APLICANDO TAXAS/RENDIMENTOS ---");
        poupanca.computarTaxas();
        corrente.computarTaxas();

        System.out.println("\nNovo Saldo Poupança: R$" + poupanca.getSaldo());
        System.out.println("\nNovo Saldo Corrente: R$" + corrente.getSaldo());

        System.out.println("\n--- REALIZANDO TRANSFERÊNCIA ---");
        TransferenciaBancaria transferencia = new TransferenciaBancaria();

        transferencia.transferirValor(poupanca, corrente, 50.0);

        System.out.println("\n--- SALDOS FINAIS ---");
        System.out.println("Saldo Poupança Final: R$" + poupanca.getSaldo());
        System.out.println("Saldo Corrente Final: R$" + corrente.getSaldo());
    }
}
