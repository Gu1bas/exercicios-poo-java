package ExContaAbstrata.Dominio;

public class ContaPoupanca extends Conta{
    public ContaPoupanca(String titular) {
        super(titular);
    }

    @Override
    public void sacar(float valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            System.out.println("Saque de " + valor + " para " + titular + " Realizado com Sucesso!");
        } else {
            System.out.println("Erro: Saldo Insuficiente em Poupança para Saque!");
        }
    }
}
