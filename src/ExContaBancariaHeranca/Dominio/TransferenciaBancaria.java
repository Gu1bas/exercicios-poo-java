package ExContaBancariaHeranca.Dominio;

public class TransferenciaBancaria {
    public void transferirValor(ContaBancaria origem, ContaBancaria destino, double valor) {
        if (origem.getSaldo() >= valor) {
            origem.retirar(valor);
            destino.depositar(valor);
            System.out.println("Transferência de R$ " + valor + " realizada com sucesso!");
        }else {
            System.out.println("Falha na transferência: saldo insuficiente na conta de origem.");
        }
    }
}
