package ExContaAbstrata.Dominio;

public class ContaCorrente extends  Conta {
    public ContaCorrente(String titular) {
        super(titular);
    }

    @Override
    public void sacar(float valor) {
        float valorTotalComTaxa = valor + 2.0f;
        this.saldo -= valorTotalComTaxa;
        System.out.println("Saque de R$" + valor + " realizado com Sucesso para" + titular);
    }
}
