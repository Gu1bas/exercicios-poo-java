package ExContaAbstrata.Dominio;

public abstract class Conta {
    protected float saldo;
    protected String titular;

    public Conta (String titular) {
        this.titular = titular;
        this.saldo = 0.0f;
    }

    public float getSaldo() {
        return this.saldo;
    }

    public void depositar(float valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado para " + titular);
        }
    }

    public abstract void sacar(float valor);
}
