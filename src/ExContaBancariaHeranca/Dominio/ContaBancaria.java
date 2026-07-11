package ExContaBancariaHeranca.Dominio;

public class ContaBancaria {
    private double saldo;

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }

    public void retirar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor;
        } else {
            System.out.println("\nSaldo insuficiente para retirada.");
        }
    }

    public void computarTaxas() {
        System.out.println("\nComputando taxa padrão de R$10.00...");
        retirar(10.00);
    }

    public double getSaldo() {
        return this.saldo;
    }
}
